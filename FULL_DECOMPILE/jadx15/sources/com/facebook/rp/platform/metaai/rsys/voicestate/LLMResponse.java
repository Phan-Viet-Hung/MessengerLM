package com.facebook.rp.platform.metaai.rsys.voicestate;

import X.18n;
import X.csz;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LLMResponse extends DataClassSuper {

    @SerializedName("genaiViewModels")
    public final GenAIViewModels genAIViewModels;

    public LLMResponse(GenAIViewModels genAIViewModels) {
        this.genAIViewModels = genAIViewModels;
    }

    public static /* synthetic */ LLMResponse copy$default(LLMResponse lLMResponse, GenAIViewModels genAIViewModels, int i, Object obj) {
        if ((i & 1) != 0) {
            genAIViewModels = lLMResponse.genAIViewModels;
        }
        return new LLMResponse(genAIViewModels);
    }

    public final GenAIViewModels component1() {
        return this.genAIViewModels;
    }

    public final LLMResponse copy(GenAIViewModels genAIViewModels) {
        return new LLMResponse(genAIViewModels);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof LLMResponse) && csz.areEqual(this.genAIViewModels, ((LLMResponse) obj).genAIViewModels));
    }

    public final GenAIViewModels getGenAIViewModels() {
        return this.genAIViewModels;
    }

    public int hashCode() {
        GenAIViewModels genAIViewModels = this.genAIViewModels;
        if (genAIViewModels == null) {
            return 0;
        }
        return genAIViewModels.hashCode();
    }

    public String toString() {
        return 18n.A0V("LLMResponse(genAIViewModels=", this.genAIViewModels);
    }
}
