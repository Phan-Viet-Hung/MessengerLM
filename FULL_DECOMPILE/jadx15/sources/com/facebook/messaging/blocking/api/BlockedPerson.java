package com.facebook.messaging.blocking.api;

import X.JDg;
import X.K8I;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.stringformat.StringFormatUtil;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.Arrays;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@AutoGenJsonDeserializer
@JsonDeserialize(using = BlockedPersonDeserializer.class)
public final class BlockedPerson implements Comparable, Parcelable {
    public static final Parcelable.Creator CREATOR = K8I.A00(19);

    @JsonProperty("fbid")
    public String fbid = null;

    @JsonProperty("name")
    public String name = null;

    @JsonProperty("block_time")
    public String _blockedDate = null;

    @JsonProperty("block_type")
    public JDg blockedType = null;

    @JsonProperty("username")
    public String userName = null;

    public BlockedPerson() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        BlockedPerson blockedPerson = (BlockedPerson) obj;
        csz.A0n(blockedPerson);
        String str = blockedPerson._blockedDate;
        String str2 = this._blockedDate;
        if (str == null) {
            return str2 == null ? 0 : -1;
        }
        if (str2 == null) {
            return 1;
        }
        return str.compareTo(str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BlockedPerson) {
                BlockedPerson blockedPerson = (BlockedPerson) obj;
                if (!csz.areEqual(this._blockedDate, blockedPerson._blockedDate) || !csz.areEqual(this.fbid, blockedPerson.fbid) || this.blockedType != blockedPerson.blockedType || !csz.areEqual(this.name, blockedPerson.name)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.fbid, this._blockedDate, this.blockedType, this.name});
    }

    public String toString() {
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("fbid %s, name %s, block_type %s, block_date %s, username %s", new Object[]{this.fbid, this.name, this.blockedType, this._blockedDate, this.userName});
        csz.A0a(strLocaleSafe);
        return strLocaleSafe;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.fbid);
        parcel.writeString(this.name);
        JDg jDg = this.blockedType;
        parcel.writeString(jDg != null ? jDg.name() : null);
        parcel.writeString(this._blockedDate);
        parcel.writeString(this.userName);
    }
}
