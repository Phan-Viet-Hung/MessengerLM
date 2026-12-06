package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;

/* JADX INFO: renamed from: X.Ld0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2492Ld0 extends DataClassSuper {
    public final long A00;
    public final GIFMetadata A01;
    public final NoteTypeEnum A02;
    public final NotePresentation A03;
    public final NotesAudienceControlType A04;
    public final Capabilities A05;
    public final Boolean A06;
    public final Integer A07;
    public final Long A08;
    public final Long A09;
    public final Long A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final List A0K;
    public final List A0L;
    public final List A0M;
    public final List A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;

    public C2492Ld0(GIFMetadata gIFMetadata, NoteTypeEnum noteTypeEnum, NotePresentation notePresentation, NotesAudienceControlType notesAudienceControlType, Capabilities capabilities, Boolean bool, Integer num, Long l, Long l2, Long l3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list, List list2, List list3, List list4, long j, boolean z, boolean z2, boolean z3) {
        this.A0J = str;
        this.A00 = j;
        this.A02 = noteTypeEnum;
        this.A08 = l;
        this.A0B = str2;
        this.A06 = bool;
        this.A0I = str3;
        this.A0F = str4;
        this.A0H = str5;
        this.A0G = str6;
        this.A0A = l2;
        this.A0C = str7;
        this.A07 = num;
        this.A0Q = z;
        this.A0L = list;
        this.A01 = gIFMetadata;
        this.A09 = l3;
        this.A03 = notePresentation;
        this.A0K = list2;
        this.A05 = capabilities;
        this.A0P = z2;
        this.A0N = list3;
        this.A0M = list4;
        this.A04 = notesAudienceControlType;
        this.A0E = str8;
        this.A0O = z3;
        this.A0D = str9;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2492Ld0) {
                C2492Ld0 c2492Ld0 = (C2492Ld0) obj;
                if (!csz.areEqual(this.A0J, c2492Ld0.A0J) || this.A00 != c2492Ld0.A00 || this.A02 != c2492Ld0.A02 || !csz.areEqual(this.A08, c2492Ld0.A08) || !csz.areEqual(this.A0B, c2492Ld0.A0B) || !csz.areEqual(this.A06, c2492Ld0.A06) || !csz.areEqual(this.A0I, c2492Ld0.A0I) || !csz.areEqual(this.A0F, c2492Ld0.A0F) || !csz.areEqual(this.A0H, c2492Ld0.A0H) || !csz.areEqual(this.A0G, c2492Ld0.A0G) || !csz.areEqual(this.A0A, c2492Ld0.A0A) || !csz.areEqual(this.A0C, c2492Ld0.A0C) || !csz.areEqual(this.A07, c2492Ld0.A07) || this.A0Q != c2492Ld0.A0Q || !csz.areEqual(this.A0L, c2492Ld0.A0L) || !csz.areEqual(this.A01, c2492Ld0.A01) || !csz.areEqual(this.A09, c2492Ld0.A09) || !csz.areEqual(this.A03, c2492Ld0.A03) || !csz.areEqual(this.A0K, c2492Ld0.A0K) || !csz.areEqual(this.A05, c2492Ld0.A05) || this.A0P != c2492Ld0.A0P || !csz.areEqual(this.A0N, c2492Ld0.A0N) || !csz.areEqual(this.A0M, c2492Ld0.A0M) || this.A04 != c2492Ld0.A04 || !csz.areEqual(this.A0E, c2492Ld0.A0E) || this.A0O != c2492Ld0.A0O || !csz.areEqual(this.A0D, c2492Ld0.A0D)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A0O, (((((((2n6.A03(this.A0P, 002.A05(this.A05, (((((((((2n6.A03(this.A0Q, (((((((((((((((((((002.A05(this.A02, Dhl.A03(this.A00, 18o.A03(this.A0J) * 31)) + 002.A04(this.A08)) * 31) + 18o.A03(this.A0B)) * 31) + 002.A04(this.A06)) * 31) + 18o.A03(this.A0I)) * 31) + 18o.A03(this.A0F)) * 31) + 18o.A03(this.A0H)) * 31) + 18o.A03(this.A0G)) * 31) + 002.A04(this.A0A)) * 31) + 18o.A03(this.A0C)) * 31) + 002.A04(this.A07)) * 31) + 002.A04(this.A0L)) * 31) + 002.A04(this.A01)) * 31) + 002.A04(this.A09)) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A0K)) * 31)) + 002.A04(this.A0N)) * 31) + 002.A04(this.A0M)) * 31) + 002.A04(this.A04)) * 31) + 18o.A03(this.A0E)) * 31) + 4HW.A07(this.A0D);
    }
}
