package dev.uraneptus.fishermens_trap.platform;

/** Loader-specific bits, found with ServiceLoader. */
public interface FTPlatform {
    boolean isDevEnvironment();
}
