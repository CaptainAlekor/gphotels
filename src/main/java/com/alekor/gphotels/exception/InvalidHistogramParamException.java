package com.alekor.gphotels.exception;

import com.alekor.gphotels.enums.HistogramParam;
import java.util.Arrays;
import java.util.stream.Collectors;

public class InvalidHistogramParamException extends RuntimeException {

    public InvalidHistogramParamException(String param) {
        super("Invalid histogram param: " + param + ". Supported: " +
            Arrays.stream(HistogramParam.values())
                .map(Enum::name)
                .map(String::toLowerCase)
                .collect(Collectors.joining(", ")));
    }
}
