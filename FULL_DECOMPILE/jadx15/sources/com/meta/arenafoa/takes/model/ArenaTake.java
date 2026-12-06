package com.meta.arenafoa.takes.model;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18m;
import X.18n;
import X.18o;
import X.2n6;
import X.7Bt;
import X.AbstractC1603L6w;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.Dhl;
import X.EnumC4122MCr;
import X.EnumC4138MDh;
import X.MBQ;
import X.Wqj;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.meta.arenafoa.reactions.model.ArenaEmojiReactionState;
import com.meta.arenafoa.upvotes.ArenaUpvoteState;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaTake implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(47);
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final MBQ A05;
    public final ArenaEmojiReactionState A06;
    public final Wqj A07;
    public final ArenaAttachedPhoto A08;
    public final ArenaGifAttachment A09;
    public final ArenaTakeAuthorRep A0A;
    public final EnumC4138MDh A0B;
    public final ArenaTakeMarketContext A0C;
    public final ArenaTakePositionTotals A0D;
    public final EnumC4122MCr A0E;
    public final ArenaTakeTicket A0F;
    public final ArenaTakeTrade A0G;
    public final ArenaUpvoteState A0H;
    public final Boolean A0I;
    public final Integer A0J;
    public final Integer A0K;
    public final Integer A0L;
    public final Integer A0M;
    public final String A0N;
    public final String A0O;
    public final String A0P;
    public final String A0Q;
    public final String A0R;
    public final String A0S;
    public final String A0T;
    public final String A0U;
    public final String A0V;
    public final String A0W;
    public final String A0X;
    public final String A0Y;
    public final String A0Z;
    public final String A0a;
    public final String A0b;
    public final String A0c;
    public final List A0d;
    public final List A0e;
    public final List A0f;
    public final boolean A0g;
    public final boolean A0h;
    public final boolean A0i;
    public final boolean A0j;

    public ArenaTake(MBQ mbq, ArenaEmojiReactionState arenaEmojiReactionState, Wqj wqj, ArenaAttachedPhoto arenaAttachedPhoto, ArenaGifAttachment arenaGifAttachment, ArenaTakeAuthorRep arenaTakeAuthorRep, EnumC4138MDh enumC4138MDh, ArenaTakeMarketContext arenaTakeMarketContext, ArenaTakePositionTotals arenaTakePositionTotals, EnumC4122MCr enumC4122MCr, ArenaTakeTicket arenaTakeTicket, ArenaTakeTrade arenaTakeTrade, ArenaUpvoteState arenaUpvoteState, Boolean bool, Integer num, Integer num2, Integer num3, Integer num4, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, List list, List list2, List list3, int i, int i2, int i3, int i4, long j, boolean z, boolean z2, boolean z3, boolean z4) {
        18m.A1B(str, str2, str4);
        csz.A0h(str5);
        csz.A0k(str7);
        this.A0T = str;
        this.A0Q = str2;
        this.A0R = str3;
        this.A0N = str4;
        this.A0O = str5;
        this.A0P = str6;
        this.A04 = j;
        this.A0W = str7;
        this.A0U = str8;
        this.A0V = str9;
        this.A0K = num;
        this.A0M = num2;
        this.A0J = num3;
        this.A0Z = str10;
        this.A0X = str11;
        this.A0b = str12;
        this.A0Y = str13;
        this.A0c = str14;
        this.A09 = arenaGifAttachment;
        this.A08 = arenaAttachedPhoto;
        this.A0i = z;
        this.A0h = z2;
        this.A0E = enumC4122MCr;
        this.A0a = str15;
        this.A02 = i;
        this.A00 = i2;
        this.A0d = list;
        this.A0S = str16;
        this.A0C = arenaTakeMarketContext;
        this.A0H = arenaUpvoteState;
        this.A0L = num4;
        this.A03 = i3;
        this.A07 = wqj;
        this.A0f = list2;
        this.A0e = list3;
        this.A0g = z3;
        this.A06 = arenaEmojiReactionState;
        this.A0j = z4;
        this.A01 = i4;
        this.A0B = enumC4138MDh;
        this.A0D = arenaTakePositionTotals;
        this.A0A = arenaTakeAuthorRep;
        this.A05 = mbq;
        this.A0F = arenaTakeTicket;
        this.A0G = arenaTakeTrade;
        this.A0I = bool;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaTake) {
                ArenaTake arenaTake = (ArenaTake) obj;
                if (!this.A0T.equals(arenaTake.A0T) || !this.A0Q.equals(arenaTake.A0Q) || !csz.areEqual(this.A0R, arenaTake.A0R) || !this.A0N.equals(arenaTake.A0N) || !this.A0O.equals(arenaTake.A0O) || !csz.areEqual(this.A0P, arenaTake.A0P) || this.A04 != arenaTake.A04 || !this.A0W.equals(arenaTake.A0W) || !csz.areEqual(this.A0U, arenaTake.A0U) || !csz.areEqual(this.A0V, arenaTake.A0V) || !csz.areEqual(this.A0K, arenaTake.A0K) || !csz.areEqual(this.A0M, arenaTake.A0M) || !csz.areEqual(this.A0J, arenaTake.A0J) || !csz.areEqual(this.A0Z, arenaTake.A0Z) || !csz.areEqual(this.A0X, arenaTake.A0X) || !csz.areEqual(this.A0b, arenaTake.A0b) || !csz.areEqual(this.A0Y, arenaTake.A0Y) || !csz.areEqual(this.A0c, arenaTake.A0c) || !csz.areEqual(this.A09, arenaTake.A09) || !csz.areEqual(this.A08, arenaTake.A08) || this.A0i != arenaTake.A0i || this.A0h != arenaTake.A0h || this.A0E != arenaTake.A0E || !csz.areEqual(this.A0a, arenaTake.A0a) || this.A02 != arenaTake.A02 || this.A00 != arenaTake.A00 || !this.A0d.equals(arenaTake.A0d) || !csz.areEqual(this.A0S, arenaTake.A0S) || !csz.areEqual(this.A0C, arenaTake.A0C) || !csz.areEqual(this.A0H, arenaTake.A0H) || !csz.areEqual(this.A0L, arenaTake.A0L) || this.A03 != arenaTake.A03 || this.A07 != arenaTake.A07 || !this.A0f.equals(arenaTake.A0f) || !this.A0e.equals(arenaTake.A0e) || this.A0g != arenaTake.A0g || !csz.areEqual(this.A06, arenaTake.A06) || this.A0j != arenaTake.A0j || this.A01 != arenaTake.A01 || this.A0B != arenaTake.A0B || !csz.areEqual(this.A0D, arenaTake.A0D) || !csz.areEqual(this.A0A, arenaTake.A0A) || this.A05 != arenaTake.A05 || !csz.areEqual(this.A0F, arenaTake.A0F) || !csz.areEqual(this.A0G, arenaTake.A0G) || !csz.areEqual(this.A0I, arenaTake.A0I)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((2n6.A03(this.A0j, (2n6.A03(this.A0g, 002.A05(this.A0e, 002.A05(this.A0f, (((((((((((002.A05(this.A0d, (((((((2n6.A03(this.A0h, 2n6.A03(this.A0i, (((((((((((((((((((((((002.A06(this.A0W, Dhl.A03(this.A04, (002.A06(this.A0O, 002.A06(this.A0N, (002.A06(this.A0Q, 18k.A0A(this.A0T)) + 18o.A03(this.A0R)) * 31)) + 18o.A03(this.A0P)) * 31)) + 18o.A03(this.A0U)) * 31) + 18o.A03(this.A0V)) * 31) + 002.A04(this.A0K)) * 31) + 002.A04(this.A0M)) * 31) + 002.A04(this.A0J)) * 31) + 18o.A03(this.A0Z)) * 31) + 18o.A03(this.A0X)) * 31) + 18o.A03(this.A0b)) * 31) + 18o.A03(this.A0Y)) * 31) + 18o.A03(this.A0c)) * 31) + 002.A04(this.A09)) * 31) + 002.A04(this.A08)) * 31)) + 002.A04(this.A0E)) * 31) + 18o.A03(this.A0a)) * 31) + this.A02) * 31) + this.A00) * 31) + 18o.A03(this.A0S)) * 31) + 002.A04(this.A0C)) * 31) + 002.A04(this.A0H)) * 31) + 002.A04(this.A0L)) * 31) + this.A03) * 31) + 002.A04(this.A07)) * 31))) + 002.A04(this.A06)) * 31) + this.A01) * 31) + 002.A04(this.A0B)) * 31) + 002.A04(this.A0D)) * 31) + 002.A04(this.A0A)) * 31) + 002.A04(this.A05)) * 31) + 002.A04(this.A0F)) * 31) + 002.A04(this.A0G)) * 31) + 18l.A04(this.A0I);
    }

    public String toString() {
        String str = this.A0T;
        String str2 = this.A0Q;
        String str3 = this.A0R;
        String str4 = this.A0N;
        String str5 = this.A0O;
        String str6 = this.A0P;
        long j = this.A04;
        String str7 = this.A0W;
        String str8 = this.A0U;
        String str9 = this.A0V;
        Integer num = this.A0K;
        Integer num2 = this.A0M;
        Integer num3 = this.A0J;
        String str10 = this.A0Z;
        String str11 = this.A0X;
        String str12 = this.A0b;
        String str13 = this.A0Y;
        String str14 = this.A0c;
        ArenaGifAttachment arenaGifAttachment = this.A09;
        ArenaAttachedPhoto arenaAttachedPhoto = this.A08;
        boolean z = this.A0i;
        boolean z2 = this.A0h;
        EnumC4122MCr enumC4122MCr = this.A0E;
        String str15 = this.A0a;
        int i = this.A02;
        int i2 = this.A00;
        List list = this.A0d;
        String str16 = this.A0S;
        ArenaTakeMarketContext arenaTakeMarketContext = this.A0C;
        ArenaUpvoteState arenaUpvoteState = this.A0H;
        Integer num4 = this.A0L;
        int i3 = this.A03;
        Wqj wqj = this.A07;
        List list2 = this.A0f;
        List list3 = this.A0e;
        boolean z3 = this.A0g;
        ArenaEmojiReactionState arenaEmojiReactionState = this.A06;
        boolean z4 = this.A0j;
        int i4 = this.A01;
        EnumC4138MDh enumC4138MDh = this.A0B;
        ArenaTakePositionTotals arenaTakePositionTotals = this.A0D;
        ArenaTakeAuthorRep arenaTakeAuthorRep = this.A0A;
        MBQ mbq = this.A05;
        ArenaTakeTicket arenaTakeTicket = this.A0F;
        ArenaTakeTrade arenaTakeTrade = this.A0G;
        Boolean bool = this.A0I;
        StringBuilder sbA0w = 001.A0w("ArenaTake(id=", str);
        sbA0w.append(", body=");
        sbA0w.append(str2);
        sbA0w.append(", contentUrl=");
        sbA0w.append(str3);
        sbA0w.append(", authorId=");
        sbA0w.append(str4);
        sbA0w.append(", authorName=");
        sbA0w.append(str5);
        sbA0w.append(", authorProfilePictureUrl=");
        sbA0w.append(str6);
        sbA0w.append(", createdTime=");
        sbA0w.append(j);
        sbA0w.append(", outcomeLabelSnapshot=");
        sbA0w.append(str7);
        sbA0w.append(", outcomeId=");
        sbA0w.append(str8);
        sbA0w.append(", outcomeLabel=");
        sbA0w.append(str9);
        sbA0w.append(", outcomeCurrentProbability=");
        sbA0w.append(num);
        sbA0w.append(", shares=");
        sbA0w.append(num2);
        sbA0w.append(", avgCost=");
        sbA0w.append(num3);
        sbA0w.append(", sourceTakeId=");
        sbA0w.append(str10);
        sbA0w.append(", photoId=");
        sbA0w.append(str11);
        sbA0w.append(", stickerId=");
        sbA0w.append(str12);
        sbA0w.append(", photoRef=");
        sbA0w.append(str13);
        sbA0w.append(", stickerRef=");
        sbA0w.append(str14);
        sbA0w.append(", gif=");
        sbA0w.append(arenaGifAttachment);
        sbA0w.append(", attachedPhoto=");
        sbA0w.append(arenaAttachedPhoto);
        sbA0w.append(", isViewerOwner=");
        sbA0w.append(z);
        sbA0w.append(", isTombstoned=");
        sbA0w.append(z2);
        sbA0w.append(", replyAudience=");
        sbA0w.append(enumC4122MCr);
        sbA0w.append(", sourceTakeRef=");
        sbA0w.append(str15);
        sbA0w.append(", commentCount=");
        sbA0w.append(i);
        sbA0w.append(", arenaCommentCount=");
        sbA0w.append(i2);
        sbA0w.append(", commentPreviewAuthors=");
        sbA0w.append(list);
        sbA0w.append(", feedbackId=");
        sbA0w.append(str16);
        sbA0w.append(", marketContext=");
        sbA0w.append(arenaTakeMarketContext);
        sbA0w.append(", upvotes=");
        sbA0w.append(arenaUpvoteState);
        sbA0w.append(", pointsDelta=");
        sbA0w.append(num4);
        sbA0w.append(", reactionCount=");
        sbA0w.append(i3);
        sbA0w.append(", viewerReaction=");
        sbA0w.append(wqj);
        sbA0w.append(", topReactions=");
        sbA0w.append(list2);
        sbA0w.append(", supportedReactions=");
        sbA0w.append(list3);
        sbA0w.append(", canViewerReact=");
        sbA0w.append(z3);
        sbA0w.append(", emojiReactions=");
        sbA0w.append(arenaEmojiReactionState);
        sbA0w.append(", viewerHasBookmarked=");
        sbA0w.append(z4);
        sbA0w.append(", bookmarkCount=");
        sbA0w.append(i4);
        sbA0w.append(", confidence=");
        sbA0w.append(enumC4138MDh);
        sbA0w.append(", viewerPositionTotals=");
        sbA0w.append(arenaTakePositionTotals);
        sbA0w.append(", authorRep=");
        sbA0w.append(arenaTakeAuthorRep);
        sbA0w.append(", result=");
        sbA0w.append(mbq);
        sbA0w.append(", ticket=");
        sbA0w.append(arenaTakeTicket);
        sbA0w.append(", originalTrade=");
        sbA0w.append(arenaTakeTrade);
        return 18n.A0U(bool, ", viewerIsFollowingAuthor=", sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A0T);
        parcel.writeString(this.A0Q);
        parcel.writeString(this.A0R);
        parcel.writeString(this.A0N);
        parcel.writeString(this.A0O);
        parcel.writeString(this.A0P);
        parcel.writeLong(this.A04);
        parcel.writeString(this.A0W);
        parcel.writeString(this.A0U);
        parcel.writeString(this.A0V);
        18n.A0o(parcel, this.A0K);
        18n.A0o(parcel, this.A0M);
        18n.A0o(parcel, this.A0J);
        parcel.writeString(this.A0Z);
        parcel.writeString(this.A0X);
        parcel.writeString(this.A0b);
        parcel.writeString(this.A0Y);
        parcel.writeString(this.A0c);
        ArenaGifAttachment arenaGifAttachment = this.A09;
        if (arenaGifAttachment == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            arenaGifAttachment.writeToParcel(parcel, i);
        }
        ArenaAttachedPhoto arenaAttachedPhoto = this.A08;
        if (arenaAttachedPhoto == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            arenaAttachedPhoto.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0i ? 1 : 0);
        parcel.writeInt(this.A0h ? 1 : 0);
        AbstractC1603L6w.A12(parcel, this.A0E);
        parcel.writeString(this.A0a);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A00);
        Iterator itA11 = 7Bt.A11(parcel, this.A0d);
        while (itA11.hasNext()) {
            AbstractC1604L6x.A0n(parcel, itA11, i);
        }
        parcel.writeString(this.A0S);
        ArenaTakeMarketContext arenaTakeMarketContext = this.A0C;
        if (arenaTakeMarketContext == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            arenaTakeMarketContext.writeToParcel(parcel, i);
        }
        parcel.writeParcelable(this.A0H, i);
        18n.A0o(parcel, this.A0L);
        parcel.writeInt(this.A03);
        AbstractC1603L6w.A12(parcel, this.A07);
        Iterator itA12 = 7Bt.A11(parcel, this.A0f);
        while (itA12.hasNext()) {
            AbstractC1604L6x.A0n(parcel, itA12, i);
        }
        Iterator itA13 = 7Bt.A11(parcel, this.A0e);
        while (itA13.hasNext()) {
            18l.A10(parcel, (Wqj) itA13.next());
        }
        parcel.writeInt(this.A0g ? 1 : 0);
        parcel.writeParcelable(this.A06, i);
        parcel.writeInt(this.A0j ? 1 : 0);
        parcel.writeInt(this.A01);
        AbstractC1603L6w.A12(parcel, this.A0B);
        ArenaTakePositionTotals arenaTakePositionTotals = this.A0D;
        if (arenaTakePositionTotals == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            arenaTakePositionTotals.writeToParcel(parcel, i);
        }
        ArenaTakeAuthorRep arenaTakeAuthorRep = this.A0A;
        if (arenaTakeAuthorRep == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            arenaTakeAuthorRep.writeToParcel(parcel, i);
        }
        AbstractC1603L6w.A12(parcel, this.A05);
        ArenaTakeTicket arenaTakeTicket = this.A0F;
        if (arenaTakeTicket == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            arenaTakeTicket.writeToParcel(parcel, i);
        }
        ArenaTakeTrade arenaTakeTrade = this.A0G;
        if (arenaTakeTrade == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            arenaTakeTrade.writeToParcel(parcel, i);
        }
        Boolean bool = this.A0I;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }
}
