package com.flexera.schneider.fnesigner;

import java.time.Instant;

/**
 * epoch wraper
 */
final class BuildVersion {
  final long build;

  public BuildVersion(final long build) {
    this.build = build;
  }

  public long getBuild() {
    return this.build;
  }

  public String getTimestamp() {
    return Instant.ofEpochMilli(this.build).toString();
  }

  public String getVersion() {
    return getTimestamp().substring(0, 10).replace("-", ".");
  }

  public String getTime() {
    return getTimestamp().substring(11, 23);
  }
}