package com.facebook.rp.platform.metaai.rsys.voicestate;

import X.0SF;
import X.4HW;
import X.csz;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MemoryUpdate extends DataClassSuper {

    @SerializedName("added_memories")
    public final NewMemory[] addedMemories;

    @SerializedName("memory_update_admin_text")
    public final String memoryUpdateAdminText;

    @SerializedName("removed_memories")
    public final StoredMemory[] removedMemories;

    public MemoryUpdate(NewMemory[] newMemoryArr, StoredMemory[] storedMemoryArr, String str) {
        this.addedMemories = newMemoryArr;
        this.removedMemories = storedMemoryArr;
        this.memoryUpdateAdminText = str;
    }

    public static /* synthetic */ MemoryUpdate copy$default(MemoryUpdate memoryUpdate, NewMemory[] newMemoryArr, StoredMemory[] storedMemoryArr, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            newMemoryArr = memoryUpdate.addedMemories;
        }
        if ((i & 2) != 0) {
            storedMemoryArr = memoryUpdate.removedMemories;
        }
        if ((i & 4) != 0) {
            str = memoryUpdate.memoryUpdateAdminText;
        }
        return new MemoryUpdate(newMemoryArr, storedMemoryArr, str);
    }

    public final NewMemory[] component1() {
        return this.addedMemories;
    }

    public final StoredMemory[] component2() {
        return this.removedMemories;
    }

    public final String component3() {
        return this.memoryUpdateAdminText;
    }

    public final MemoryUpdate copy(NewMemory[] newMemoryArr, StoredMemory[] storedMemoryArr, String str) {
        return new MemoryUpdate(newMemoryArr, storedMemoryArr, str);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MemoryUpdate) {
                MemoryUpdate memoryUpdate = (MemoryUpdate) obj;
                if (!csz.areEqual(this.addedMemories, memoryUpdate.addedMemories) || !csz.areEqual(this.removedMemories, memoryUpdate.removedMemories) || !csz.areEqual(this.memoryUpdateAdminText, memoryUpdate.memoryUpdateAdminText)) {
                }
            }
            return false;
        }
        return true;
    }

    public final NewMemory[] getAddedMemories() {
        return this.addedMemories;
    }

    public final String getMemoryUpdateAdminText() {
        return this.memoryUpdateAdminText;
    }

    public final StoredMemory[] getRemovedMemories() {
        return this.removedMemories;
    }

    public int hashCode() {
        NewMemory[] newMemoryArr = this.addedMemories;
        int iHashCode = (newMemoryArr == null ? 0 : Arrays.hashCode(newMemoryArr)) * 31;
        StoredMemory[] storedMemoryArr = this.removedMemories;
        return ((iHashCode + (storedMemoryArr == null ? 0 : Arrays.hashCode(storedMemoryArr))) * 31) + 4HW.A07(this.memoryUpdateAdminText);
    }

    public String toString() {
        return 0SF.A1E("MemoryUpdate(addedMemories=", Arrays.toString(this.addedMemories), ", removedMemories=", Arrays.toString(this.removedMemories), ", memoryUpdateAdminText=", this.memoryUpdateAdminText, ")");
    }
}
