package com.facebook.rsys.ai.gen;

import X.001;
import X.002;
import X.18o;
import X.4HW;
import X.656;
import X.ANS;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class ModelOverrides {
    public static 656 CONVERTER = C5556Mro.A00(0);
    public static long sMcfTypeId;
    public final String historyOverride;
    public final String inferenceApi;
    public final String modelTier;
    public final Boolean safetyLlmEnabled;
    public final String streamingLlmHostOverride;
    public final String streamingLlmPortOverride;
    public final String systemPrompt;
    public final String temperature;
    public final String topK;
    public final String topP;

    public class Builder {
        public String historyOverride;
        public String inferenceApi;
        public String modelTier;
        public Boolean safetyLlmEnabled;
        public String streamingLlmHostOverride;
        public String streamingLlmPortOverride;
        public String systemPrompt;
        public String temperature;
        public String topK;
        public String topP;

        public ModelOverrides build() {
            return new ModelOverrides(this);
        }
    }

    public ModelOverrides(Builder builder) {
        this.modelTier = builder.modelTier;
        this.topP = builder.topP;
        this.topK = builder.topK;
        this.temperature = builder.temperature;
        this.inferenceApi = builder.inferenceApi;
        this.systemPrompt = builder.systemPrompt;
        this.safetyLlmEnabled = builder.safetyLlmEnabled;
        this.streamingLlmHostOverride = builder.streamingLlmHostOverride;
        this.streamingLlmPortOverride = builder.streamingLlmPortOverride;
        this.historyOverride = builder.historyOverride;
    }

    public static native ModelOverrides createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ModelOverrides) {
                ModelOverrides modelOverrides = (ModelOverrides) obj;
                String str = this.modelTier;
                String str2 = modelOverrides.modelTier;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.topP;
                    String str4 = modelOverrides.topP;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    String str5 = this.topK;
                    String str6 = modelOverrides.topK;
                    if (str5 == null) {
                        if (str6 != null) {
                            return false;
                        }
                    } else if (str5.equals(str6)) {
                    }
                    String str7 = this.temperature;
                    String str8 = modelOverrides.temperature;
                    if (str7 == null) {
                        if (str8 != null) {
                            return false;
                        }
                    } else if (str7.equals(str8)) {
                    }
                    String str9 = this.inferenceApi;
                    String str10 = modelOverrides.inferenceApi;
                    if (str9 == null) {
                        if (str10 != null) {
                            return false;
                        }
                    } else if (str9.equals(str10)) {
                    }
                    String str11 = this.systemPrompt;
                    String str12 = modelOverrides.systemPrompt;
                    if (str11 == null) {
                        if (str12 != null) {
                            return false;
                        }
                    } else if (str11.equals(str12)) {
                    }
                    Boolean bool = this.safetyLlmEnabled;
                    Boolean bool2 = modelOverrides.safetyLlmEnabled;
                    if (bool == null) {
                        if (bool2 != null) {
                            return false;
                        }
                    } else if (bool.equals(bool2)) {
                    }
                    String str13 = this.streamingLlmHostOverride;
                    String str14 = modelOverrides.streamingLlmHostOverride;
                    if (str13 == null) {
                        if (str14 != null) {
                            return false;
                        }
                    } else if (str13.equals(str14)) {
                    }
                    String str15 = this.streamingLlmPortOverride;
                    String str16 = modelOverrides.streamingLlmPortOverride;
                    if (str15 == null) {
                        if (str16 != null) {
                            return false;
                        }
                    } else if (str15.equals(str16)) {
                    }
                    String str17 = this.historyOverride;
                    String str18 = modelOverrides.historyOverride;
                    if (str17 == null) {
                        if (str18 != null) {
                            return false;
                        }
                    } else if (str17.equals(str18)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((ANT.A01(18o.A03(this.modelTier)) + 18o.A03(this.topP)) * 31) + 18o.A03(this.topK)) * 31) + 18o.A03(this.temperature)) * 31) + 18o.A03(this.inferenceApi)) * 31) + 18o.A03(this.systemPrompt)) * 31) + 002.A04(this.safetyLlmEnabled)) * 31) + 18o.A03(this.streamingLlmHostOverride)) * 31) + 18o.A03(this.streamingLlmPortOverride)) * 31) + 4HW.A07(this.historyOverride);
    }

    public String toString() {
        StringBuilder sbA0v = 001.A0v("ModelOverrides{modelTier=");
        sbA0v.append(this.modelTier);
        sbA0v.append(",topP=");
        sbA0v.append(this.topP);
        sbA0v.append(",topK=");
        sbA0v.append(this.topK);
        sbA0v.append(",temperature=");
        sbA0v.append(this.temperature);
        sbA0v.append(",inferenceApi=");
        sbA0v.append(this.inferenceApi);
        sbA0v.append(",systemPrompt=");
        sbA0v.append(this.systemPrompt);
        sbA0v.append(",safetyLlmEnabled=");
        sbA0v.append(this.safetyLlmEnabled);
        sbA0v.append(",streamingLlmHostOverride=");
        sbA0v.append(this.streamingLlmHostOverride);
        sbA0v.append(",streamingLlmPortOverride=");
        sbA0v.append(this.streamingLlmPortOverride);
        sbA0v.append(",historyOverride=");
        return ANS.A0s(this.historyOverride, sbA0v);
    }
}
