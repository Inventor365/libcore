/*
 * Copyright (C) 2026 Lunaris AOSP
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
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

    /**
     * Enables ROM method hooking for the current process, registering the static Java
     * dispatcher {@code Object dispatchHook(long hookId, Object thisObject, Object[] args)}
     * and deoptimizing AOT/boot-image code in this process so hooks cannot be bypassed by
     * pre-compiled inlining.
     */
    public static native boolean enableForProcess(Method dispatchMethod);

    /**
     * Hooks the target {@link Executable} (method or constructor) and returns a positive
     * opaque hook ID, or {@code 0} if the target cannot be hooked.
     */
    public static native long hookMethod(Executable target);

    /**
     * Invokes the original unhooked implementation of a previously hooked executable.
     */
    public static native Object invokeOriginal(long hookId, Object thisObject, Object[] args)
            throws Throwable;

    /**
     * Forces the target executable out of compiled/JIT code into interpreter execution.
     */
    public static native boolean deoptimizeMethod(Executable target);

    /**
     * Returns whether the given executable currently has a native ART hook installed.
     */
    public static native boolean isMethodHooked(Executable target);
}
