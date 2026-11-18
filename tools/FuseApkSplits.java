package com.keyboard.qwerton.tools;

import com.reandroid.apk.ApkModule;
import java.io.File;
import java.util.Arrays;

/**
 * Merges split APKs (density drawables, feature splits) into a unified base APK
 * so that all density resources (like Shift key 0x7f0805ba / xem.webp) are
 * present in resources.arsc before Morphe's patcher executes.
 */
public final class FuseApkSplits {
    public static void main(String[] args) {
        File baseFile = new File(args.length > 0 ? args[0] : "input/gboard.apk");
        File splitsDir = new File(args.length > 1 ? args[1] : "input/splits");
        File outFile = new File(args.length > 2 ? args[2] : "input/fused_gboard.apk");

        if (!baseFile.isFile()) {
            System.err.println("Base APK not found at: " + baseFile.getAbsolutePath());
            System.exit(1);
        }

        try {
            System.out.println("Loading base APK: " + baseFile.getName() + " (" + baseFile.length() + " bytes)...");
            ApkModule baseModule = ApkModule.loadApkFile(baseFile);

            if (splitsDir.isDirectory()) {
                // Focus on split_config APKs (density drawables, language assets, keycaps)
                // and skip feature splits with deflated native libs to ensure extractNativeLibs="false" compliance
                File[] splits = splitsDir.listFiles((dir, name) -> name.startsWith("split_config.") && name.endsWith(".apk"));
                if (splits == null || splits.length == 0) {
                    // Fallback to all split config files
                    splits = splitsDir.listFiles((dir, name) -> name.contains("config") && name.endsWith(".apk"));
                }
                if (splits != null && splits.length > 0) {
                    Arrays.sort(splits);
                    for (File splitFile : splits) {
                        System.out.println("Merging split: " + splitFile.getName() + " (" + splitFile.length() + " bytes)...");
                        try {
                            ApkModule splitModule = ApkModule.loadApkFile(splitFile);
                            baseModule.merge(splitModule, true);
                            System.out.println(" -> Successfully merged " + splitFile.getName());
                        } catch (Exception e) {
                            System.err.println(" -> Warning: Failed to merge " + splitFile.getName() + ": " + e.getMessage());
                        }
                    }
                } else {
                    System.out.println("No split APKs found in " + splitsDir.getAbsolutePath());
                }
            }

            System.out.println("Writing unified fused APK to: " + outFile.getAbsolutePath() + "...");
            baseModule.writeApk(outFile);
            System.out.println("[OK] Fused APK created successfully! Size: " + outFile.length() + " bytes.");
        } catch (Throwable t) {
            System.err.println("Failed to fuse APK splits: " + t.getMessage());
            t.printStackTrace();
            System.exit(1);
        }
    }
}
