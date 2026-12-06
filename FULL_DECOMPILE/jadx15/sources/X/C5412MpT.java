package X;

import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import com.facebook.presence.note.models.shared.MentionData;
import com.facebook.ui.emoji.model.Emoji;
import java.text.BreakIterator;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: X.MpT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5412MpT implements InputFilter {
    public final List A00;
    public final int A01;
    public final 1PS A02;
    public final 1Pz A03;
    public final Pattern A04;

    public C5412MpT(1PS r2, 1Pz r3, int i) {
        csz.A0n(r2);
        this.A02 = r2;
        this.A03 = r3;
        this.A01 = i;
        Pattern patternCompile = Pattern.compile("\\n");
        csz.A0a(patternCompile);
        this.A04 = patternCompile;
        this.A00 = 001.A0z();
    }

    public static final int A00(String str) {
        csz.A0n(str);
        List listBaX = Fv7.A0y().BaX(str);
        Iterator it = listBaX.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((Emoji) it.next()).A00.length();
        }
        return (str.length() - length) + listBaX.size();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C5412MpT)) {
            return false;
        }
        C5412MpT c5412MpT = (C5412MpT) obj;
        return csz.areEqual(this.A03, c5412MpT.A03) && this.A01 == c5412MpT.A01;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        int i5;
        int i6;
        Object next;
        1Pz r1;
        csz.A0q(charSequence, 0);
        if (18m.A1N(charSequence, this.A04)) {
            if ((spanned instanceof Editable) && (r1 = this.A03) != null) {
                APp.A08(this.A02, r1);
            }
            return "";
        }
        if (spanned == null || (i5 = i2 - i) < (i6 = i4 - i3)) {
            return null;
        }
        List<MentionData> list = this.A00;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((MentionData) next).A00 + 1 != i3);
        MentionData mentionData = (MentionData) next;
        if (mentionData != null) {
            if (mentionData.A03.substring(1).equals(charSequence.subSequence(i, i2 - 1))) {
                return null;
            }
        }
        if (spanned.length() <= 0 && !list.isEmpty()) {
            CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
            if ((list instanceof Collection) && list.isEmpty()) {
                return null;
            }
            for (MentionData mentionData2 : list) {
                int i7 = mentionData2.A00;
                if (i7 >= 0 && i7 < charSequenceSubSequence.length()) {
                    String str = mentionData2.A03;
                    if (csz.areEqual(charSequenceSubSequence.subSequence(i7, Math.min(i7 + str.length(), charSequenceSubSequence.length())), str)) {
                    }
                }
            }
            return null;
        }
        CharSequence charSequenceSubSequence2 = spanned.subSequence(i3, i4);
        int iA00 = this.A01 - (A00(spanned.toString()) - i6);
        int iA01 = A00((i < i2 ? charSequence.subSequence(i, i2) : charSequence).toString());
        if (iA00 <= 0) {
            return charSequenceSubSequence2;
        }
        if (iA00 >= iA01) {
            return null;
        }
        if (i5 <= 1) {
            int i8 = iA00 + i;
            int i9 = i8 - 1;
            if (Character.isHighSurrogate(charSequence.charAt(i9))) {
                i8 = i9;
                if (i9 == i) {
                    return charSequenceSubSequence2;
                }
            }
            return charSequence.subSequence(i, i8);
        }
        String strA12 = AbstractC1601L6u.A12(charSequence, i, i2);
        csz.A0q(strA12, 0);
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(strA12);
        int i10 = 0;
        while (true) {
            int next2 = characterInstance.next();
            if (next2 == -1 || A00(strA12.substring(0, next2)) > iA00) {
                break;
            }
            i10 = next2;
        }
        String strSubstring = strA12.substring(0, i10);
        return strSubstring.length() > 0 ? strSubstring : charSequenceSubSequence2;
    }

    public int hashCode() {
        1Pz r0 = this.A03;
        return ((r0 != null ? r0.hashCode() : 0) * 31) + this.A01;
    }
}
