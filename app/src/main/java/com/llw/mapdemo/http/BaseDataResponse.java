package com.llw.mapdemo.http;

/**
 * 基础response状态
 * @param <T>
 */
public class BaseDataResponse<T> extends BaseResponse{

    private T result;             // 具体的数据结果

    public T getResult() {
        return result;
    }

    public void setResult(T result) {
        this.result = result;
    }
}
