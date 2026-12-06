package X;

import android.graphics.Typeface;
import android.text.Editable;
import android.text.Spannable;
import android.text.TextWatcher;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.models.shared.MentionData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mpc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5421Mpc implements TextWatcher {
    public Editable A00;
    public C4712MaO A01;
    public 02y A02;
    public boolean A04;
    public boolean A05;
    public final LifecycleCoroutineScope A06;
    public final FbUserSession A07;
    public final boolean A0F;
    public final 19I A08 = 19H.A00(98847);
    public final 19I A0A = 19H.A00(147469);
    public final 19I A09 = 19h.A00(16394);
    public final 0V3 A0E = 0Uz.A01(L7B.A06(58));
    public final List A0C = 001.A0z();
    public final List A0B = 001.A0z();
    public 02y A03 = new 02y(0, 0);
    public final 0V3 A0D = C6559NMh.A01(0Rv.A0C, this, 73);

    public C5421Mpc(LifecycleCoroutineScope lifecycleCoroutineScope, FbUserSession fbUserSession, boolean z) {
        this.A07 = fbUserSession;
        this.A06 = lifecycleCoroutineScope;
        this.A0F = z;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String str;
        19I.A0H(this.A08);
        this.A00 = editable;
        if (this.A0F && (editable instanceof Spannable) && !this.A05) {
            try {
                this.A05 = true;
                List list = this.A0B;
                if (list.isEmpty()) {
                    4aj.A06((Typeface) this.A0E.getValue(), editable, this.A07, (4aj) 19I.A0F(this.A0A), this.A0C, (Function0) null, false);
                } else {
                    List listA1O = QJb.A1O(list);
                    list.clear();
                    if (this.A04 && AbstractC1602L6v.A0E(this.A03) == AbstractC1602L6v.A0D(this.A03)) {
                        List listA00 = NCK.A00(listA1O, 9);
                        ArrayList arrayListA0z = 001.A0z();
                        Iterator it = listA00.iterator();
                        while (true) {
                            String str2 = null;
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            02y r2 = (02y) next;
                            MentionData mentionData = (MentionData) r2.first;
                            MentionData mentionData2 = (MentionData) r2.second;
                            String str3 = mentionData.A03;
                            if (mentionData2 != null) {
                                str2 = mentionData2.A03;
                            }
                            ANS.A1I(str3, str2, next, arrayListA0z);
                        }
                        Iterator it2 = arrayListA0z.iterator();
                        while (it2.hasNext()) {
                            02y r1 = 18k.A1B(it2);
                            MentionData mentionData3 = (MentionData) r1.first;
                            MentionData mentionData4 = (MentionData) r1.second;
                            int i = mentionData3.A00;
                            int iMin = Math.min((mentionData3.A03.length() + i) - 1, editable.length());
                            if (mentionData4 == null || (str = mentionData4.A03) == null) {
                                str = "";
                            }
                            editable.replace(i, iMin, str);
                        }
                    }
                    ArrayList arrayListA0z2 = 001.A0z();
                    Iterator it3 = listA1O.iterator();
                    while (it3.hasNext()) {
                        Object obj = 18k.A1B(it3).second;
                        if (obj != null) {
                            arrayListA0z2.add(obj);
                        }
                    }
                    List list2 = this.A0C;
                    list2.clear();
                    list2.addAll(arrayListA0z2);
                    C4712MaO c4712MaO = this.A01;
                    if (c4712MaO != null) {
                        List list3 = c4712MaO.A00.A03;
                        list3.clear();
                        list3.addAll(arrayListA0z2);
                        C1791LFi.A06(c4712MaO.A01).A0i(c4712MaO.A02, arrayListA0z2);
                    }
                    4aj r9 = (4aj) 19I.A0F(this.A0A);
                    FbUserSession fbUserSession = this.A07;
                    csz.A0t(editable, "null cannot be cast to non-null type android.text.Spannable");
                    4aj.A06((Typeface) this.A0E.getValue(), editable, fbUserSession, r9, list2, (Function0) null, false);
                }
                this.A05 = false;
                this.A00 = editable;
            } catch (Throwable th) {
                this.A05 = false;
                this.A00 = editable;
                throw th;
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ArrayList arrayListA02;
        List listA03;
        ((6IF) 19I.A0F(this.A08)).beforeTextChanged(charSequence, i, i2, i3);
        if (this.A0F && (charSequence instanceof Spannable)) {
            this.A04 = ANS.A1S(i3, i2);
            List list = this.A0B;
            list.clear();
            if (ANS.A1Q(AbstractC1602L6v.A0E(this.A03), AbstractC1602L6v.A0D(this.A03))) {
                19I.A0F(this.A0A);
                List list2 = this.A0C;
                List listA05 = 4aj.A05(list2, i, i3 - i2);
                19I.A0F(this.A0A);
                List listA04 = 4aj.A04(charSequence, list2, AbstractC1602L6v.A0E(this.A03), AbstractC1602L6v.A0D(this.A03));
                ArrayList arrayListA1B = QJb.A1B(list2, listA05);
                arrayListA02 = 39B.A02(arrayListA1B);
                Iterator it = arrayListA1B.iterator();
                while (it.hasNext()) {
                    02y r0 = 18k.A1B(it);
                    Object obj = r0.first;
                    arrayListA02.add(listA04.contains(obj) ? 02y.A00(obj, (Object) null) : 02y.A00(obj, r0.second));
                }
            } else {
                19I.A0F(this.A0A);
                List list3 = this.A0C;
                MentionData mentionDataA01 = 4aj.A01(charSequence, list3, i, i3 < i2);
                if (mentionDataA01 == null) {
                    19I.A0F(this.A0A);
                    listA03 = 4aj.A05(list3, i, i3 - i2);
                } else {
                    boolean z = this.A04;
                    19I r1 = this.A0A;
                    if (z) {
                        19I.A0F(r1);
                        MentionData mentionDataA00 = 4aj.A00(mentionDataA01, i);
                        int length = mentionDataA00 == null ? -mentionDataA01.A03.length() : mentionDataA00.A03.length() - mentionDataA01.A03.length();
                        19I.A0F(this.A0A);
                        listA03 = 4aj.A03(mentionDataA00, list3, mentionDataA01.A00, length);
                    } else {
                        19I.A0F(r1);
                        ArrayList arrayListA1B2 = QJb.A1B(list3, 4aj.A05(list3, i, i3 - i2));
                        arrayListA02 = 39B.A02(arrayListA1B2);
                        Iterator it2 = arrayListA1B2.iterator();
                        while (it2.hasNext()) {
                            02y r2 = 18k.A1B(it2);
                            Object obj2 = r2.first;
                            arrayListA02.add(csz.areEqual(obj2, mentionDataA01) ? 02y.A00(obj2, (Object) null) : 02y.A00(obj2, r2.second));
                        }
                    }
                }
                arrayListA02 = QJb.A1B(list3, listA03);
            }
            list.addAll(arrayListA02);
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C4712MaO c4712MaO;
        csz.A0n(charSequence);
        ((6IF) 19I.A0F(this.A08)).onTextChanged(charSequence, i, i2, i3);
        if (this.A0F && (charSequence instanceof Spannable)) {
            int i4 = i3 - i2;
            if (i4 > 0 && charSequence.charAt(i) == '@' && (i == 0 || 1Ss.A00(charSequence.charAt(i - 1)))) {
                int i5 = i4 + i;
                int length = charSequence.length();
                if (i5 > length) {
                    i5 = length;
                }
                this.A02 = AbstractC1603L6w.A0s(i, i5);
                C4712MaO c4712MaO2 = this.A01;
                if (c4712MaO2 != null) {
                    c4712MaO2.A01(i, AbstractC1601L6u.A12(charSequence, i, i5));
                    return;
                }
                return;
            }
            02y r0 = this.A02;
            if (r0 != null) {
                int iA0E = AbstractC1602L6v.A0E(r0);
                int iA0D = AbstractC1602L6v.A0D(r0);
                02y r1 = null;
                if (iA0E + 1 <= i && i <= iA0D) {
                    Integer numValueOf = Integer.valueOf(iA0E);
                    int i6 = iA0D + i4;
                    int length2 = charSequence.length();
                    if (i6 <= length2) {
                        length2 = i6;
                    }
                    r1 = 4HX.A0v(numValueOf, length2);
                }
                this.A02 = r1;
                if (r1 != null && (c4712MaO = this.A01) != null) {
                    c4712MaO.A01(AbstractC1602L6v.A0E(r1), AbstractC1601L6u.A12(charSequence, AbstractC1602L6v.A0E(r1), AbstractC1602L6v.A0D(r1)));
                    return;
                }
                C4712MaO c4712MaO3 = this.A01;
                if (c4712MaO3 != null) {
                    c4712MaO3.A00();
                }
            }
        }
    }
}
