package com.facebook.rsys.metaaivoicestate.gen;

import X.001;
import X.002;
import X.18l;
import X.18o;
import X.656;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class MetaAiSessionInfo {
    public static 656 CONVERTER = C5556Mro.A00(19);
    public static long sMcfTypeId;
    public final AipRecordingResult aipRecordingResult;
    public final String errorMsg;
    public final MediaUploadComplete mediaUploadComplete;
    public final String threadId;

    public MetaAiSessionInfo(String str, String str2, AipRecordingResult aipRecordingResult, MediaUploadComplete mediaUploadComplete) {
        this.threadId = str;
        this.errorMsg = str2;
        this.aipRecordingResult = aipRecordingResult;
        this.mediaUploadComplete = mediaUploadComplete;
    }

    public static native MetaAiSessionInfo createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiSessionInfo) {
                MetaAiSessionInfo metaAiSessionInfo = (MetaAiSessionInfo) obj;
                String str = this.threadId;
                String str2 = metaAiSessionInfo.threadId;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.errorMsg;
                    String str4 = metaAiSessionInfo.errorMsg;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    AipRecordingResult aipRecordingResult = this.aipRecordingResult;
                    AipRecordingResult aipRecordingResult2 = metaAiSessionInfo.aipRecordingResult;
                    if (aipRecordingResult == null) {
                        if (aipRecordingResult2 != null) {
                            return false;
                        }
                    } else if (aipRecordingResult.equals(aipRecordingResult2)) {
                    }
                    MediaUploadComplete mediaUploadComplete = this.mediaUploadComplete;
                    MediaUploadComplete mediaUploadComplete2 = metaAiSessionInfo.mediaUploadComplete;
                    if (mediaUploadComplete == null) {
                        if (mediaUploadComplete2 != null) {
                            return false;
                        }
                    } else if (mediaUploadComplete.equals(mediaUploadComplete2)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((ANT.A01(18o.A03(this.threadId)) + 18o.A03(this.errorMsg)) * 31) + 002.A04(this.aipRecordingResult)) * 31) + 18l.A04(this.mediaUploadComplete);
    }

    public String toString() {
        StringBuilder sbA0v = 001.A0v("MetaAiSessionInfo{threadId=");
        sbA0v.append(this.threadId);
        sbA0v.append(",errorMsg=");
        sbA0v.append(this.errorMsg);
        sbA0v.append(",aipRecordingResult=");
        sbA0v.append(this.aipRecordingResult);
        sbA0v.append(",mediaUploadComplete=");
        return ANT.A0j(this.mediaUploadComplete, sbA0v);
    }
}
