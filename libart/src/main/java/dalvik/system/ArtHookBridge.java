/*
 * SPDX-FileCopyrightText: 2026 Neoteric OS
 * SPDX-License-Identifier: Apache-2.0
 */

package dalvik.system;

import java.lang.reflect.Executable;
import java.lang.reflect.Method;

/**
 * Internal ROM-only ART method hooking bridge used for built-in Pixel Launcher enhancements.
 *
 * @hide For internal runtime use only.
 */
public final class ArtHookBridge {
    private ArtHookBridge() {}

    public static native boolean enableForProcess(Method dispatchMethod);

    public static native long hookMethod(Executable target);

    public static native Object invokeOriginal(long hookId, Object thisObject, Object[] args)
            throws Throwable;

    public static native boolean deoptimizeMethod(Executable target);

    public static native boolean isMethodHooked(Executable target);
}
