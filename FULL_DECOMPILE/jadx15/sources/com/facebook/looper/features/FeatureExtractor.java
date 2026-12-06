package com.facebook.looper.features;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public interface FeatureExtractor {
    boolean getBool(long j);

    long[] getBoolIds();

    double getFloat(long j);

    long[] getFloatIds();

    long getId();

    long getInt(long j);

    long[] getIntIds();

    long getIntSingleCategorical(long j);

    long[] getIntSingleCategoricalIds();
}
