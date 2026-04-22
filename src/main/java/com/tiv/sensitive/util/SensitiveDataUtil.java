package com.tiv.sensitive.util;

import com.tiv.sensitive.sdk.Mask;

/**
 * 敏感信息处理工具
 */
public class SensitiveDataUtil {

    private SensitiveDataUtil() {
    }

    public static String customizeMask(final String sensitiveData,
                                       final int frontCharCount,
                                       final int tailCharCount,
                                       int hiddenCharCount) {
        if (StringUtil.isBlank(sensitiveData)) {
            return sensitiveData;
        }

        String trim = sensitiveData.trim();
        int len = trim.length();

        // 校验参数
        if (frontCharCount < 0 || tailCharCount < 0 || hiddenCharCount < 0 || frontCharCount + tailCharCount > len) {
            return trim;
        }

        StringBuilder sb = new StringBuilder();
        int beginMaskIndex = frontCharCount - 1;
        int endMaskIndex = len - tailCharCount;

        // 拼接前半部分数据
        if (beginMaskIndex >= 0 && beginMaskIndex < len) {
            sb.append(trim, 0, frontCharCount);
        }

        // 拼接中间脱敏字符
        hiddenCharCount = hiddenCharCount != 0 ? hiddenCharCount : len - frontCharCount - tailCharCount;

        for (int i = 0; i < hiddenCharCount; i++) {
            sb.append(Mask.DEFAULT_MASK_CHAR);
        }

        // 拼接后半部分数据
        if (endMaskIndex >= 0 && endMaskIndex < len) {
            sb.append(trim.substring(endMaskIndex));
        }

        return sb.toString();
    }

}