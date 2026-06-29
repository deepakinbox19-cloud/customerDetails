package com.customer.rest.Exception;

public class ResponseMsg {
    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    String msg;
    public ResponseMsg(String msg) {
        this.msg = msg;
    }


}
