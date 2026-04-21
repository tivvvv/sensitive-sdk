package com.tiv.sensitive.sdk;

/**
 * 脱敏接口
 */
public interface Mask {

    /**
     * 默认脱敏字符
     */
    char DEFAULT_MASK_CHAR = '*';

    /**
     * 脱敏
     *
     * @param fieldValue
     * @param addition
     * @return
     */
    String maskSensitive(Object fieldValue, String[] addition);

    /**
     * 是否清空
     *
     * @return
     */
    boolean isClean();

}