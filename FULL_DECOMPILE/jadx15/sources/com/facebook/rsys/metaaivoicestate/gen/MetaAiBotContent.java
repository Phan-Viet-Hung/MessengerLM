package com.facebook.rsys.metaaivoicestate.gen;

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
public class MetaAiBotContent {
    public static 656 CONVERTER = C5556Mro.A00(17);
    public static long sMcfTypeId;
    public final GenAiBizAgentViewModel bizAgentViewModel;
    public final String botResponseId;
    public final String botSpeakerId;
    public final MetaAiCaption caption;
    public final Boolean isProactive;
    public final String llmResponseContents;
    public final String otid;
    public final GenAiTextPromptViewModel textPrompts;

    public MetaAiBotContent(MetaAiCaption metaAiCaption, String str, String str2, Boolean bool, GenAiTextPromptViewModel genAiTextPromptViewModel, String str3, GenAiBizAgentViewModel genAiBizAgentViewModel, String str4) {
        this.caption = metaAiCaption;
        this.llmResponseContents = str;
        this.otid = str2;
        this.isProactive = bool;
        this.textPrompts = genAiTextPromptViewModel;
        this.botResponseId = str3;
        this.bizAgentViewModel = genAiBizAgentViewModel;
        this.botSpeakerId = str4;
    }

    public static native MetaAiBotContent createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiBotContent) {
                MetaAiBotContent metaAiBotContent = (MetaAiBotContent) obj;
                MetaAiCaption metaAiCaption = this.caption;
                MetaAiCaption metaAiCaption2 = metaAiBotContent.caption;
                if (metaAiCaption != null ? metaAiCaption.equals(metaAiCaption2) : metaAiCaption2 == null) {
                    String str = this.llmResponseContents;
                    String str2 = metaAiBotContent.llmResponseContents;
                    if (str == null) {
                        if (str2 != null) {
                            return false;
                        }
                    } else if (str.equals(str2)) {
                    }
                    String str3 = this.otid;
                    String str4 = metaAiBotContent.otid;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    Boolean bool = this.isProactive;
                    Boolean bool2 = metaAiBotContent.isProactive;
                    if (bool == null) {
                        if (bool2 != null) {
                            return false;
                        }
                    } else if (bool.equals(bool2)) {
                    }
                    GenAiTextPromptViewModel genAiTextPromptViewModel = this.textPrompts;
                    GenAiTextPromptViewModel genAiTextPromptViewModel2 = metaAiBotContent.textPrompts;
                    if (genAiTextPromptViewModel == null) {
                        if (genAiTextPromptViewModel2 != null) {
                            return false;
                        }
                    } else if (genAiTextPromptViewModel.equals(genAiTextPromptViewModel2)) {
                    }
                    String str5 = this.botResponseId;
                    String str6 = metaAiBotContent.botResponseId;
                    if (str5 == null) {
                        if (str6 != null) {
                            return false;
                        }
                    } else if (str5.equals(str6)) {
                    }
                    GenAiBizAgentViewModel genAiBizAgentViewModel = this.bizAgentViewModel;
                    GenAiBizAgentViewModel genAiBizAgentViewModel2 = metaAiBotContent.bizAgentViewModel;
                    if (genAiBizAgentViewModel == null) {
                        if (genAiBizAgentViewModel2 != null) {
                            return false;
                        }
                    } else if (genAiBizAgentViewModel.equals(genAiBizAgentViewModel2)) {
                    }
                    String str7 = this.botSpeakerId;
                    String str8 = metaAiBotContent.botSpeakerId;
                    if (str7 == null) {
                        if (str8 != null) {
                            return false;
                        }
                    } else if (str7.equals(str8)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((ANT.A01(002.A04(this.caption)) + 18o.A03(this.llmResponseContents)) * 31) + 18o.A03(this.otid)) * 31) + 002.A04(this.isProactive)) * 31) + 002.A04(this.textPrompts)) * 31) + 18o.A03(this.botResponseId)) * 31) + 002.A04(this.bizAgentViewModel)) * 31) + 4HW.A07(this.botSpeakerId);
    }

    public String toString() {
        StringBuilder sbA0v = 001.A0v("MetaAiBotContent{caption=");
        sbA0v.append(this.caption);
        sbA0v.append(",llmResponseContents=");
        sbA0v.append(this.llmResponseContents);
        sbA0v.append(",otid=");
        sbA0v.append(this.otid);
        sbA0v.append(",isProactive=");
        sbA0v.append(this.isProactive);
        sbA0v.append(",textPrompts=");
        sbA0v.append(this.textPrompts);
        sbA0v.append(",botResponseId=");
        sbA0v.append(this.botResponseId);
        sbA0v.append(",bizAgentViewModel=");
        sbA0v.append(this.bizAgentViewModel);
        sbA0v.append(",botSpeakerId=");
        return ANS.A0s(this.botSpeakerId, sbA0v);
    }
}
