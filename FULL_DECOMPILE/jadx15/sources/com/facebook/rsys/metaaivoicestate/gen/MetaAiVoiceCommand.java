package com.facebook.rsys.metaaivoicestate.gen;

import X.001;
import X.18k;
import X.18o;
import X.656;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class MetaAiVoiceCommand {
    public static 656 CONVERTER = C5556Mro.A00(24);
    public static long sMcfTypeId;
    public final CommandData commandData;
    public final String commandId;
    public final int commandType;
    public final String error;

    public MetaAiVoiceCommand(String str, int i, String str2, CommandData commandData) {
        str.getClass();
        commandData.getClass();
        this.commandId = str;
        this.commandType = i;
        this.error = str2;
        this.commandData = commandData;
    }

    public static native MetaAiVoiceCommand createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiVoiceCommand) {
                MetaAiVoiceCommand metaAiVoiceCommand = (MetaAiVoiceCommand) obj;
                if (this.commandId.equals(metaAiVoiceCommand.commandId) && this.commandType == metaAiVoiceCommand.commandType) {
                    String str = this.error;
                    String str2 = metaAiVoiceCommand.error;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        if (this.commandData.equals(metaAiVoiceCommand.commandData)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.commandData, (((ANT.A08(this.commandId) + this.commandType) * 31) + 18o.A03(this.error)) * 31);
    }

    public String toString() {
        StringBuilder sbA0v = 001.A0v("MetaAiVoiceCommand{commandId=");
        sbA0v.append(this.commandId);
        sbA0v.append(",commandType=");
        sbA0v.append(this.commandType);
        sbA0v.append(",error=");
        sbA0v.append(this.error);
        sbA0v.append(",commandData=");
        return ANT.A0j(this.commandData, sbA0v);
    }
}
