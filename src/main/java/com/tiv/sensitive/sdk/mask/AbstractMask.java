package com.tiv.sensitive.sdk.mask;

import com.tiv.sensitive.sdk.Mask;

public abstract class AbstractMask implements Mask {

    @Override
    public String maskSensitive(Object fieldValue, String[] addition) {
        if (fieldValue == null) {
            return handleNull();
        }
        if (fieldValue.toString().isEmpty()) {
            return handleEmpty();
        }
        return doMaskSensitive(fieldValue, addition);
    }

    @Override
    public boolean isClean() {
        return false;
    }

    protected String handleNull() {
        return null;
    }

    protected String handleEmpty() {
        return "";
    }

    protected abstract String doMaskSensitive(Object fieldValue, String[] addition);

}