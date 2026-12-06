package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import java.util.List;

/* JADX INFO: renamed from: X.Lds, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2524Lds extends DataClassSuper {
    public final 2lG A00;
    public final 8eU A01;
    public final C2422Lbj A02;
    public final NotesAudienceControlType A03;
    public final String A04;
    public final String A05;
    public final List A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;

    public C2524Lds(2lG r2, 8eU r3, C2422Lbj c2422Lbj, NotesAudienceControlType notesAudienceControlType, String str, String str2, List list, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.A02 = c2422Lbj;
        this.A03 = notesAudienceControlType;
        this.A05 = str;
        this.A04 = str2;
        this.A0D = z;
        this.A0E = z2;
        this.A0F = z3;
        this.A07 = z4;
        this.A0A = z5;
        this.A06 = list;
        this.A0B = z6;
        this.A0C = z7;
        this.A01 = r3;
        this.A00 = r2;
        this.A08 = z8;
        this.A09 = z9;
    }

    public static /* synthetic */ C2524Lds A03(C2524Lds c2524Lds, C2422Lbj c2422Lbj, NotesAudienceControlType notesAudienceControlType, String str, String str2, List list, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        C2422Lbj c2422Lbj2 = c2422Lbj;
        NotesAudienceControlType notesAudienceControlType2 = notesAudienceControlType;
        String str3 = str;
        String str4 = str2;
        List list2 = list;
        boolean z5 = z;
        boolean z6 = z2;
        boolean z7 = z3;
        boolean z8 = z4;
        if ((i & 1) != 0) {
            c2422Lbj2 = c2524Lds.A02;
        }
        if ((i & 2) != 0) {
            notesAudienceControlType2 = c2524Lds.A03;
        }
        if ((i & 4) != 0) {
            str3 = c2524Lds.A05;
        }
        if ((i & 8) != 0) {
            str4 = c2524Lds.A04;
        }
        boolean z9 = (i & 16) != 0 ? c2524Lds.A0D : false;
        boolean z10 = c2524Lds.A0E;
        boolean z11 = c2524Lds.A0F;
        boolean z12 = c2524Lds.A07;
        if ((i & 256) != 0) {
            z5 = c2524Lds.A0A;
        }
        if ((i & 512) != 0) {
            list2 = c2524Lds.A06;
        }
        if ((i & 1024) != 0) {
            z6 = c2524Lds.A0B;
        }
        if ((i & 2048) != 0) {
            z7 = c2524Lds.A0C;
        }
        8eU r1 = c2524Lds.A01;
        2lG r0 = c2524Lds.A00;
        if ((i & 16384) != 0) {
            z8 = c2524Lds.A08;
        }
        boolean z13 = c2524Lds.A09;
        csz.A0n(c2422Lbj2);
        return new C2524Lds(r0, r1, c2422Lbj2, notesAudienceControlType2, str3, str4, list2, z9, z10, z11, z12, z5, z6, z7, z8, z13);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2524Lds) {
                C2524Lds c2524Lds = (C2524Lds) obj;
                if (!csz.areEqual(this.A02, c2524Lds.A02) || this.A03 != c2524Lds.A03 || !csz.areEqual(this.A05, c2524Lds.A05) || !csz.areEqual(this.A04, c2524Lds.A04) || this.A0D != c2524Lds.A0D || this.A0E != c2524Lds.A0E || this.A0F != c2524Lds.A0F || this.A07 != c2524Lds.A07 || this.A0A != c2524Lds.A0A || !csz.areEqual(this.A06, c2524Lds.A06) || this.A0B != c2524Lds.A0B || this.A0C != c2524Lds.A0C || this.A01 != c2524Lds.A01 || this.A00 != c2524Lds.A00 || this.A08 != c2524Lds.A08 || this.A09 != c2524Lds.A09) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A09, 2n6.A03(this.A08, (((2n6.A03(this.A0C, 2n6.A03(this.A0B, (2n6.A03(this.A0A, 2n6.A03(this.A07, 2n6.A03(this.A0F, 2n6.A03(this.A0E, 2n6.A03(this.A0D, (((((18k.A07(this.A02) + 002.A04(this.A03)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A04)) * 31))))) + 002.A04(this.A06)) * 31)) + 002.A04(this.A01)) * 31) + 18l.A04(this.A00)) * 31));
    }
}
