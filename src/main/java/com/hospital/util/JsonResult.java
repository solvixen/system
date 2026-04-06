package com.hospital.util;

import java.util.HashMap;

public class JsonResult extends HashMap<String, Object> {

    public static JsonResult success(String message) {
        JsonResult result = new JsonResult();
        result.put("success", true);
        result.put("code", 200);
        result.put("message", message);
        return result;
    }

    public static JsonResult success(String message, Object data) {
        JsonResult result = new JsonResult();
        result.put("success", true);
        result.put("code", 200);
        result.put("message", message);
        result.put("data", data);
        return result;
    }

    public static JsonResult error(String message) {
        JsonResult result = new JsonResult();
        result.put("success", false);
        result.put("code", 500);
        result.put("message", message);
        return result;
    }
}