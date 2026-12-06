package com.facebook.rsys.metaaivoicestate.gen;

import X.001;
import X.002;
import X.656;
import X.ANS;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class DeepDiveState {
    public static 656 CONVERTER = C5556Mro.A00(14);
    public static long sMcfTypeId;
    public final DeepDivePlaybackSection currentSection;
    public final ArrayList discussedSubjects;
    public final Map postDisplayTitles;
    public final ArrayList snapshots;

    public DeepDiveState(DeepDivePlaybackSection deepDivePlaybackSection, ArrayList arrayList, ArrayList arrayList2, Map map) {
        ANS.A1G(arrayList, arrayList2, map);
        this.currentSection = deepDivePlaybackSection;
        this.discussedSubjects = arrayList;
        this.snapshots = arrayList2;
        this.postDisplayTitles = map;
    }

    public static native DeepDiveState createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DeepDiveState) {
                DeepDiveState deepDiveState = (DeepDiveState) obj;
                DeepDivePlaybackSection deepDivePlaybackSection = this.currentSection;
                DeepDivePlaybackSection deepDivePlaybackSection2 = deepDiveState.currentSection;
                if (deepDivePlaybackSection != null ? deepDivePlaybackSection.equals(deepDivePlaybackSection2) : deepDivePlaybackSection2 == null) {
                    if (!this.discussedSubjects.equals(deepDiveState.discussedSubjects) || !this.snapshots.equals(deepDiveState.snapshots) || !this.postDisplayTitles.equals(deepDiveState.postDisplayTitles)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.snapshots, 002.A05(this.discussedSubjects, ANT.A01(002.A04(this.currentSection)))) + this.postDisplayTitles.hashCode();
    }

    public String toString() {
        StringBuilder sbA0v = 001.A0v("DeepDiveState{currentSection=");
        sbA0v.append(this.currentSection);
        sbA0v.append(",discussedSubjects=");
        sbA0v.append(this.discussedSubjects);
        sbA0v.append(",snapshots=");
        sbA0v.append(this.snapshots);
        sbA0v.append(",postDisplayTitles=");
        return ANT.A0j(this.postDisplayTitles, sbA0v);
    }
}
