package X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.format.DateUtils;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceType;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: X.MyZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5972MyZ implements 0Jq {
    public final int $t;
    public final Object A00;

    public C5972MyZ(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public ArrayList Bza() {
        IntentFilter[] intentFilterArr;
        IntentFilter intentFilter;
        switch (this.$t) {
            case 0:
                return 001.A11(Arrays.asList(new IntentFilter(18j.A00(298))));
            case TonePalette.NEUTRAL /* 1 */:
                intentFilterArr = new IntentFilter[1];
                intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.DATE_CHANGED");
                intentFilter.addAction(18j.A00(651));
                intentFilter.addAction(18j.A00(299));
                break;
            default:
                intentFilterArr = new IntentFilter[1];
                intentFilter = new IntentFilter(ANQ.A00(112));
                break;
        }
        intentFilterArr[0] = intentFilter;
        return 3Bc.A0B(intentFilterArr);
    }

    public void EzR(Context context, Intent intent, 0Md r61) {
        switch (this.$t) {
            case 0:
                3nw.A00((3nw) this.A00);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                StatusComposerViewModel statusComposerViewModel = (StatusComposerViewModel) this.A00;
                Yoq yoq = statusComposerViewModel.A0u;
                C2519LdU c2519LdU = (C2519LdU) yoq.getValue();
                boolean z = c2519LdU.A0P;
                if (z) {
                    String dateTime = DateUtils.formatDateTime(0ZN.A00(), 19I.A00(statusComposerViewModel.A0d), 524314);
                    csz.A0a(dateTime);
                    if (!dateTime.equals(c2519LdU.A06)) {
                        boolean z2 = c2519LdU.A0T;
                        boolean z3 = c2519LdU.A0M;
                        boolean z4 = c2519LdU.A0e;
                        boolean z5 = c2519LdU.A0S;
                        boolean z6 = c2519LdU.A0Q;
                        boolean z7 = c2519LdU.A0U;
                        boolean z8 = c2519LdU.A0I;
                        boolean z9 = c2519LdU.A0N;
                        boolean z10 = c2519LdU.A0V;
                        boolean z11 = c2519LdU.A0R;
                        boolean z12 = c2519LdU.A0L;
                        boolean z13 = c2519LdU.A0K;
                        boolean z14 = c2519LdU.A0E;
                        boolean z15 = c2519LdU.A0D;
                        boolean z16 = c2519LdU.A0H;
                        boolean z17 = c2519LdU.A0F;
                        boolean z18 = c2519LdU.A0G;
                        boolean z19 = c2519LdU.A0B;
                        boolean z20 = c2519LdU.A0O;
                        boolean z21 = c2519LdU.A0C;
                        Integer num = c2519LdU.A05;
                        boolean z22 = c2519LdU.A0W;
                        List list = c2519LdU.A09;
                        List list2 = c2519LdU.A08;
                        int i = c2519LdU.A00;
                        int i2 = c2519LdU.A01;
                        int i3 = c2519LdU.A02;
                        boolean z23 = c2519LdU.A0J;
                        boolean z24 = c2519LdU.A0b;
                        boolean z25 = c2519LdU.A0a;
                        boolean z26 = c2519LdU.A0c;
                        boolean z27 = c2519LdU.A0f;
                        boolean z28 = c2519LdU.A0g;
                        boolean z29 = c2519LdU.A0h;
                        boolean z30 = c2519LdU.A0d;
                        boolean z31 = c2519LdU.A0Y;
                        boolean z32 = c2519LdU.A0X;
                        AudienceType audienceType = c2519LdU.A03;
                        C2379Lb2 c2379Lb2 = c2519LdU.A04;
                        String str = c2519LdU.A07;
                        boolean z33 = c2519LdU.A0Z;
                        List list3 = c2519LdU.A0A;
                        AbstractC1603L6w.A1Q(num, list, list2, audienceType, list3);
                        Dhh.A1I(yoq, new C2519LdU(audienceType, c2379Lb2, num, dateTime, str, list, list2, list3, i, i2, i3, z2, z, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14, z15, z16, z17, z18, z19, z20, z21, z22, z23, z24, z25, z26, z27, z28, z29, z30, z31, z32, z33));
                    }
                }
                break;
            default:
                ((C4354MMe) this.A00).A04.invoke();
                break;
        }
    }
}
