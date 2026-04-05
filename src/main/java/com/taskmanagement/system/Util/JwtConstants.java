package com.taskmanagement.system.Util;

public class JwtConstants {

	public static final String SECRET_KEY =
            "mysecretkeymysecretkeymysecretkeymysecretkey";

    public static final long ACCESS_TOKEN_VALIDITY =
            1000 * 60 * 15; // 15 minutes

    public static final long REFRESH_TOKEN_VALIDITY =
            1000 * 60 * 60 * 24 * 7; // 7 days

    public static final String TOKEN_PREFIX = "Bearer ";

    public static final String HEADER = "Authorization";
}
