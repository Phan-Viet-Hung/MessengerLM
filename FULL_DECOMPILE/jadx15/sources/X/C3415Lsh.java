package X;

import com.facebook.messaging.socialmessenger.creation.audience.model.AudiencePickerRow;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceSelection;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceType;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lsh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3415Lsh extends 1NX {
    public final AudienceType A00;
    public final String A01;
    public final List A02;
    public final Function0 A03;
    public final Function0 A04;
    public final Function1 A05;
    public final boolean A06;
    public final Integer A07;

    public C3415Lsh(AudienceType audienceType, Integer num, String str, List list, Function0 function0, Function0 function1, Function1 function2, boolean z) {
        csz.A0n(list);
        csz.A0k(num);
        this.A02 = list;
        this.A00 = audienceType;
        this.A01 = str;
        this.A05 = function2;
        this.A03 = function0;
        this.A04 = function1;
        this.A06 = z;
        this.A07 = num;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r17) throws 0Up {
        MBK mbk;
        String strA0W;
        Object next;
        csz.A0q(r17, 0);
        int iIntValue = this.A07.intValue();
        if (iIntValue == 0) {
            mbk = MBK.ON_MEDIA;
        } else {
            if (iIntValue != 1) {
                throw 18k.A1A();
            }
            mbk = MBK.CREATION;
        }
        r17.A09(-944733901, 0);
        try {
            List list = this.A02;
            AudienceType audienceType = this.A00;
            String str = this.A01;
            List listA15 = Fv6.A15(r17, C1617L7k.A04(this, 75), new Object[]{list, audienceType, str});
            Iterator it = listA15.iterator();
            while (true) {
                strA0W = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                AudiencePickerRow audiencePickerRow = (AudiencePickerRow) next;
                if (audiencePickerRow.A02 == 0Rv.A00 && Rf6.A00(audiencePickerRow, audienceType, str)) {
                    break;
                }
            }
            AudiencePickerRow audiencePickerRow2 = (AudiencePickerRow) next;
            if (audiencePickerRow2 != null) {
                AudienceSelection audienceSelection = audiencePickerRow2.A01;
                if (audienceSelection != null) {
                    strA0W = 18n.A0W(":", audienceSelection.A04, 001.A0t(audienceSelection.A00, "audience:"));
                } else {
                    strA0W = "create_list";
                }
            }
            r17.A09(-944733900, 0);
            Function1 function1A02 = L8W.A02(r17, this, 77);
            r17.A09(-944733899, 0);
            Function0 function0A11 = Fv3.A11(r17, C1617L7k.A04(this, 74));
            r17.A09(-944733898, 0);
            List listA16 = Fv6.A15(r17, C1664L9f.A03(listA15, r17, 0), new Object[]{listA15});
            r17.A09(-944733897, 0);
            List listA17 = Fv6.A15(r17, new C6560NMi(r17, this, listA15, listA16, function0A11, function1A02), new Object[]{listA15, listA16, Boolean.valueOf(this.A06), 20, function1A02, function0A11});
            csz.A0q(listA17, 0);
            C2777LiP c2777LiP = new C2777LiP();
            c2777LiP.A02 = listA17;
            c2777LiP.A01 = strA0W;
            c2777LiP.A00 = mbk;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c2777LiP;
        } catch (Throwable th) {
            r17.A07();
            throw th;
        }
    }
}
