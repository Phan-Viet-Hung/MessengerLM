package com.facebook.rp.platform.metaai.rsys.voicestate;

import X.001;
import X.18l;
import X.18n;
import X.18o;
import X.csz;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StreamingStateViewModel extends DataClassSuper {

    @SerializedName("streaming_state")
    public final String streamingState;

    @SerializedName("tool_name")
    public final Integer toolName;

    public StreamingStateViewModel(String str, Integer num) {
        this.streamingState = str;
        this.toolName = num;
    }

    public static /* synthetic */ StreamingStateViewModel copy$default(StreamingStateViewModel streamingStateViewModel, String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = streamingStateViewModel.streamingState;
        }
        if ((i & 2) != 0) {
            num = streamingStateViewModel.toolName;
        }
        return new StreamingStateViewModel(str, num);
    }

    public final String component1() {
        return this.streamingState;
    }

    public final Integer component2() {
        return this.toolName;
    }

    public final StreamingStateViewModel copy(String str, Integer num) {
        return new StreamingStateViewModel(str, num);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StreamingStateViewModel) {
                StreamingStateViewModel streamingStateViewModel = (StreamingStateViewModel) obj;
                if (!csz.areEqual(this.streamingState, streamingStateViewModel.streamingState) || !csz.areEqual(this.toolName, streamingStateViewModel.toolName)) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getStreamingState() {
        return this.streamingState;
    }

    public final Integer getToolName() {
        return this.toolName;
    }

    public int hashCode() {
        return (18o.A03(this.streamingState) * 31) + 18l.A04(this.toolName);
    }

    public String toString() {
        return 18n.A0U(this.toolName, ", toolName=", 001.A0w("StreamingStateViewModel(streamingState=", this.streamingState));
    }
}
