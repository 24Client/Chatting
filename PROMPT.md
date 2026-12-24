# Feature Prompt: Chat GUI Scale, Custom Input Background, Copy Notification Toggle & Shift-Copy Without Sender

Add four customisation features to Polyfrost's `Chatting` mod for Minecraft 1.8.9 (Ornithe):
1. Independent Chat GUI Scale (scales both the chat history and chat input box, while composing cleanly with vanilla's Chat Scale slider).
2. Custom Chat Input Box Background Color (full RGBA color picker with alpha channel, so `#00000000` hides the typing bar completely).
3. Toggle to disable the "Copied to clipboard" popup notification when copying a message.
4. Shift-copy modifier to strip the sender/username prefix when copying a chat message.

---

## Feature 1: Independent Chat GUI Scale
Let the user keep Minecraft's global GUI Scale at one value (e.g. 2) while setting an independent "Chat GUI Scale" (e.g. 3) that scales both the chat messages and the chat input box, while continuing to compose with vanilla's Chat Scale slider (e.g. 75% of scale 3 for chat messages, full scale 3 for the input bar).

### Requirements
1. Add a OneConfig setting "Chat GUI Scale" under Chat Window supporting "Vanilla", integer scales 1x-6x, and "Auto".
2. Do not override, clamp, or fight vanilla's `chatScale` slider (0%-100%); it must multiply on top of the Chat GUI Scale for chat messages.
3. Keep both closed/open chat history (`ChatComponent` via `GameGui.render`) and the open `ChatScreen` (`init`, `resize`, orthographic `render`, and `handleInputs` mouse coordinates) in sync so chat never jumps size when opening or closing the input bar.
4. Ensure `ChatComponent.getMessageAt` raw mouse hit-testing, Chatting hover highlights, per-line copy/delete buttons, chat tabs, search box, clickable URLs, tooltips, and line wrapping/height clamping all operate accurately at the overridden scale without mutating global `guiScale` for the rest of the HUD or other screens.

---

## Feature 2: Custom Chat Input Field Background Color (with Alpha)
1. Add a "Custom Input Background" toggle (default `false`) and an RGBA "Input Background Color" picker (default `#80000000`) under General, alongside the existing chat background color settings.
2. When alpha is 0 (`#00000000`), skip rendering the input bar background rectangle completely while keeping typed text, cursor, and selection highlight visible.
3. Work seamlessly alongside Chatting's tabs, search bar, rounded corners, and buttons.

---

## Feature 3: Toggle to Disable "Copied to clipboard" Notification Popup
1. Add a "Show Copy Notification" boolean switch (default `true`) beside the right-click-to-copy settings under Buttons.
2. When disabled, copying a chat message copies cleanly to the system clipboard without dispatching OneConfig's "Copied to clipboard" toast notification.

---

## Feature 4: Shift-Copy Modifier to Strip Sender / Username Prefix
1. When holding Shift and right-clicking a chat message to copy it (or Shift + right-clicking the per-line Copy button, preserving Shift + left-click on the Copy button as Screenshot Message), strip the leading sender/username prefix from the copied text so only the message body is copied (e.g. `<joelheath24> hello world!` -> `hello world!`).
2. Handle common server formats in addition to vanilla `<username>` (timestamps, rank/team tags, Hypixel ranked/channel/PM prefixes such as `[MVP+] user: ...`, `Guild > ...:`, `Party > ...:`, `From ...:`, and known online players in bare `user: ...` format), preserving formatting codes attached to the message body when Alt is held.
3. Safely leave server/system messages without a recognized sender prefix (such as `-- GUILD: Epic awesome guild --` or `Tip: ...`) unchanged without crashing or copying empty strings.

---

## Feature 5: Tab-Matched Chat Bar Buttons, Shared Scale & Zero-Alpha Background Skip
1. Size and align the bottom-right global chat buttons (Search, Clear History, Screenshot) to match the `12px`-tall Chat Tabs (`ALL`, `PARTY`, `GUILD`, `PM`) and search bar (`12×12` padded box with centered `9×9` icon, flush at `y = height - 26 .. height - 14`, `2px` right margin, `2px` gaps) and expose `ChatButtons.globalButtonSize()` so PolyPlus's Emoji Picker button matches the exact same `12×12` padded layout.
2. Add a "Chat Bar Button Scale" slider (`0.75x`–`2.5x`, step `0.05x`, default `1.0x`) under Buttons that scales the global chat buttons, Emoji Picker button, and Chat Tabs proportionally from the shared `12px` baseline, reserving matching horizontal space for the Search input box so enlarged buttons never overlap.
3. Skip filling button and tab background quads when the configured RGBA color's alpha channel is 0.

---

## Feature 6: Chat Tab Hotkeys (All / Party / Guild / PM)
1. Add four OneConfig keybinds under Tabs (dependent on Chat Tabs):
   - `Switch to All Chat`
   - `Switch to Party Chat`
   - `Switch to Guild Chat`
   - `Switch to Private Messages`
2. Re-register loaded keybind actions cleanly on config initialize and keybind callbacks so bindings persist across restarts.
3. Allow hotkeys to trigger in-game (no screen open), and also inside `ChatScreen` when bound to non-typing triggers (Ctrl/Alt/Meta combos, mouse buttons, or function/navigation keys) without hijacking normal typing when bound to plain printable keys.

---

## Verification
- Add unit tests for the Chat GUI Scale coordinate/clamping math, global button and scaled chat tab math, tab hotkey filtering, and the sender-prefix stripping logic.
- Verify with `:1.8.9:build` (including `MixinTest`, Checkstyle, ErrorProne, and Detekt).
