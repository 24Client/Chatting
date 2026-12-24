package org.polyfrost.chatting.chat;

import org.polyfrost.chatting.config.ChattingConfig;

public final class ChatButtons {

    public static final int BUTTON_WIDTH = 9;

    public static final int BUTTON_GAP = 1;

    public static final int GLOBAL_BUTTON_BASE_SIZE = 12;

    public static final int GLOBAL_BUTTON_GAP = 2;

    public static final int GLOBAL_BUTTON_RIGHT_EDGE = 2;

    public static final int GLOBAL_BUTTON_BOTTOM_EDGE = 14;

    public static final float MIN_GLOBAL_BUTTON_SCALE = 0.75f;

    public static final float MAX_GLOBAL_BUTTON_SCALE = 2.5f;

    // the + 4 + 4 in ChatComponent's background fill
    public static final int BACKGROUND_RIGHT_PADDING = 8;

    // the pose.translate(4, 0) in ChatComponent#render which the buttons are drawn without
    public static final int TEXT_LEFT_OFFSET = 4;

    public static final int BACKGROUND_RIGHT_EDGE = TEXT_LEFT_OFFSET + BACKGROUND_RIGHT_PADDING;

    private ChatButtons() {
    }

    public static int globalButtonSize() {
        return globalButtonSize(ChattingConfig.INSTANCE.getGlobalButtonScale());
    }

    public static int globalButtonSize(float scale) {
        float clamped = Math.max(MIN_GLOBAL_BUTTON_SCALE, Math.min(MAX_GLOBAL_BUTTON_SCALE, scale));
        return Math.max(8, Math.round(GLOBAL_BUTTON_BASE_SIZE * clamped));
    }

    public static int globalButtonIconSize() {
        return globalButtonIconSize(ChattingConfig.INSTANCE.getGlobalButtonScale());
    }

    public static int globalButtonIconSize(float scale) {
        float clamped = Math.max(MIN_GLOBAL_BUTTON_SCALE, Math.min(MAX_GLOBAL_BUTTON_SCALE, scale));
        return Math.max(6, Math.round(BUTTON_WIDTH * clamped));
    }

    public static int globalButtonIconOffset(int buttonSize, int iconSize) {
        return Math.max(0, (buttonSize - iconSize + 1) / 2);
    }

    public static int globalButtonStep() {
        return globalButtonStep(globalButtonSize());
    }

    public static int globalButtonStep(int buttonSize) {
        return buttonSize + GLOBAL_BUTTON_GAP;
    }

    public static int globalButtonRightX(int screenWidth) {
        return globalButtonRightX(screenWidth, globalButtonSize());
    }

    public static int globalButtonRightX(int screenWidth, int buttonSize) {
        return screenWidth - GLOBAL_BUTTON_RIGHT_EDGE - buttonSize;
    }

    public static int globalButtonY(int screenHeight) {
        return globalButtonY(screenHeight, globalButtonSize());
    }

    public static int globalButtonY(int screenHeight, int buttonSize) {
        return screenHeight - GLOBAL_BUTTON_BOTTOM_EDGE - buttonSize;
    }

    public static int perLineButtonCount() {
        int count = 0;
        if (ChattingConfig.INSTANCE.getChatCopy()) count++;
        if (ChattingConfig.INSTANCE.getChatDelete()) count++;
        return count;
    }

    public static int globalButtonCount() {
        int count = 0;
        if (ChattingConfig.INSTANCE.getChatScreenshot()) count++;
        if (ChattingConfig.INSTANCE.getChatDeleteHistory()) count++;
        if (ChattingConfig.INSTANCE.getChatSearch()) count++;
        return count;
    }

    public static boolean hasPerLineButtons() {
        return perLineButtonCount() > 0;
    }

    public static boolean hasGlobalButtons() {
        return globalButtonCount() > 0;
    }

    public static int perLineButtonsWidth() {
        int count = perLineButtonCount();
        if (count == 0) return 0;
        return count * BUTTON_WIDTH + (count - 1) * BUTTON_GAP;
    }

    public static int extraBackgroundWidth() {
        if (!ChattingConfig.INSTANCE.getExtendBG()) return 0;
        return perLineButtonsWidth();
    }
}
