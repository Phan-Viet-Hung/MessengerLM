package X;

import android.graphics.Typeface;
import android.text.Editable;
import android.text.Spannable;
import android.text.TextWatcher;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.presence.note.animatedemoji.NotesAnimatedEmoji;
import com.facebook.presence.note.mentions.NotesMentionsController;
import com.facebook.presence.note.models.shared.MentionData;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mpe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5423Mpe implements TextWatcher {
    public Editable A00;
    public C4710MaM A01;
    public 02y A02;
    public boolean A04;
    public boolean A06;
    public final LifecycleCoroutineScope A07;
    public final FbUserSession A08;
    public final boolean A0G;
    public final 0MK A09 = 18v.A00(98847);
    public final 0MK A0C = 18v.A00(147469);
    public final 0MK A0B = 18w.A00(16394);
    public final 0MK A0A = 18v.A00(98855);
    public final List A0E = 001.A0z();
    public final List A0D = 001.A0z();
    public boolean A05 = true;
    public 02y A03 = new 02y(0, 0);
    public final 0V3 A0F = C6559NMh.A01(0Rv.A0C, this, 31);

    public C5423Mpe(LifecycleCoroutineScope lifecycleCoroutineScope, FbUserSession fbUserSession, boolean z) {
        this.A08 = fbUserSession;
        this.A07 = lifecycleCoroutineScope;
        this.A0G = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A00(Editable editable, C5423Mpe c5423Mpe) throws 0S4 {
        if (editable instanceof Spannable) {
            Object[] spans = editable.getSpans(0, editable.length(), LBD.class);
            csz.A0a(spans);
            for (Object obj : spans) {
                editable.removeSpan(obj);
            }
            if (c5423Mpe.A05 && ((NotesAnimatedEmoji) 18k.A0n(c5423Mpe.A0A)).A03(editable.toString())) {
                editable.setSpan(new LBD(), 0, editable.length(), 33);
                C4710MaM c4710MaM = c5423Mpe.A01;
                if (c4710MaM != null) {
                    NotesCreationFragment notesCreationFragment = c4710MaM.A01;
                    String str = notesCreationFragment.A0T;
                    int length = str != null ? str.length() : 0;
                    LithoView lithoView = notesCreationFragment.A07;
                    if (lithoView == null) {
                        Fv3.A18();
                        throw 0S4.createAndThrow();
                    }
                    APp.A0A(lithoView.A0B, notesCreationFragment.A14, length, length);
                }
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) throws 0S4 {
        List list;
        4aj r9;
        FbUserSession fbUserSession;
        String str;
        18l.A1N(this.A09);
        A00(editable, this);
        this.A00 = editable;
        if (this.A0G && (editable instanceof Spannable) && !this.A06) {
            try {
                this.A06 = true;
                List list2 = this.A0D;
                if (list2.isEmpty()) {
                    r9 = (4aj) 18k.A0n(this.A0C);
                    fbUserSession = this.A08;
                    list = this.A0E;
                } else {
                    List listA1O = QJb.A1O(list2);
                    list2.clear();
                    if (this.A04 && AbstractC1602L6v.A0E(this.A03) == AbstractC1602L6v.A0D(this.A03)) {
                        List listA00 = NCK.A00(listA1O, 8);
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
                    list = this.A0E;
                    list.clear();
                    list.addAll(arrayListA0z2);
                    C4710MaM c4710MaM = this.A01;
                    if (c4710MaM != null) {
                        NotesCreationFragment notesCreationFragment = c4710MaM.A01;
                        NotesMentionsController notesMentionsController = notesCreationFragment.A0C;
                        if (notesMentionsController == null) {
                            csz.A0x("mentionsController");
                            throw 0S4.createAndThrow();
                        }
                        List list3 = notesMentionsController.A03;
                        list3.clear();
                        list3.addAll(arrayListA0z2);
                        List list4 = ((C5412MpT) notesCreationFragment.A1H.getValue()).A00;
                        list4.clear();
                        list4.addAll(arrayListA0z2);
                    }
                    r9 = (4aj) 18k.A0n(this.A0C);
                    fbUserSession = this.A08;
                    csz.A0t(editable, "null cannot be cast to non-null type android.text.Spannable");
                }
                4aj.A06((Typeface) null, editable, fbUserSession, r9, list, (Function0) null, false);
                this.A06 = false;
                this.A00 = editable;
            } catch (Throwable th) {
                this.A06 = false;
                this.A00 = editable;
                throw th;
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ArrayList arrayListA02;
        List listA03;
        ((6IF) 18k.A0n(this.A09)).beforeTextChanged(charSequence, i, i2, i3);
        if (this.A0G && (charSequence instanceof Spannable)) {
            this.A04 = ANS.A1S(i3, i2);
            List list = this.A0D;
            list.clear();
            if (ANS.A1Q(AbstractC1602L6v.A0E(this.A03), AbstractC1602L6v.A0D(this.A03))) {
                18k.A0n(this.A0C);
                List list2 = this.A0E;
                List listA05 = 4aj.A05(list2, i, i3 - i2);
                18k.A0n(this.A0C);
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
                18k.A0n(this.A0C);
                List list3 = this.A0E;
                MentionData mentionDataA01 = 4aj.A01(charSequence, list3, i, i3 < i2);
                if (mentionDataA01 == null) {
                    18k.A0n(this.A0C);
                    listA03 = 4aj.A05(list3, i, i3 - i2);
                } else {
                    boolean z = this.A04;
                    0MK r1 = this.A0C;
                    if (z) {
                        18k.A0n(r1);
                        MentionData mentionDataA00 = 4aj.A00(mentionDataA01, i);
                        int length = mentionDataA00 == null ? -mentionDataA01.A03.length() : mentionDataA00.A03.length() - mentionDataA01.A03.length();
                        18k.A0n(this.A0C);
                        listA03 = 4aj.A03(mentionDataA00, list3, mentionDataA01.A00, length);
                    } else {
                        18k.A0n(r1);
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

    /* JADX WARN: Code duplicated, block: B:39:0x0099  */
    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        02y r4;
        C4710MaM c4710MaM;
        csz.A0n(charSequence);
        ((6IF) 18k.A0n(this.A09)).onTextChanged(charSequence, i, i2, i3);
        if (this.A0G && (charSequence instanceof Spannable)) {
            int i4 = i3 - i2;
            if (i4 > 0 && charSequence.charAt(i) == '@' && (i == 0 || 1Ss.A00(charSequence.charAt(i - 1)))) {
                int i5 = i4 + i;
                int length = charSequence.length();
                if (i5 <= length) {
                    length = i5;
                }
                this.A02 = AbstractC1603L6w.A0s(i, length);
                C4710MaM c4710MaM2 = this.A01;
                if (c4710MaM2 != null) {
                    c4710MaM2.A01(i, AbstractC1601L6u.A12(charSequence, i, length));
                    return;
                }
                return;
            }
            02y r0 = this.A02;
            if (r0 != null) {
                int iA0E = AbstractC1602L6v.A0E(r0);
                int iA0D = AbstractC1602L6v.A0D(r0);
                int i6 = i + i3;
                if (i2 + i <= iA0D) {
                    i6 = i4 + iA0D;
                }
                if (iA0E + 1 > i || i > iA0D) {
                    r4 = null;
                } else {
                    Integer numValueOf = Integer.valueOf(iA0E);
                    int length2 = charSequence.length();
                    if (i6 <= length2) {
                        length2 = i6;
                    }
                    r4 = 4HX.A0v(numValueOf, length2);
                    if (AbstractC1602L6v.A0E(r4) >= AbstractC1602L6v.A0D(r4)) {
                        r4 = null;
                    }
                }
                this.A02 = r4;
                if (r4 != null && (c4710MaM = this.A01) != null) {
                    c4710MaM.A01(AbstractC1602L6v.A0E(r4), AbstractC1601L6u.A12(charSequence, AbstractC1602L6v.A0E(r4), AbstractC1602L6v.A0D(r4)));
                    return;
                }
                C4710MaM c4710MaM3 = this.A01;
                if (c4710MaM3 != null) {
                    c4710MaM3.A00();
                }
            }
        }
    }
}
