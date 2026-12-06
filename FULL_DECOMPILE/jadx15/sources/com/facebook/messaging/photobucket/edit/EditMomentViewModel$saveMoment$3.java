package com.facebook.messaging.photobucket.edit;

import X.001;
import X.002;
import X.04M;
import X.0Rv;
import X.0SF;
import X.0sS;
import X.18k;
import X.18l;
import X.19I;
import X.1EX;
import X.1G9;
import X.1HI;
import X.39B;
import X.4HV;
import X.5Bx;
import X.7Br;
import X.B7e;
import X.B7g;
import X.HqC;
import X.Hw6;
import X.IoH;
import X.Iod;
import X.Ioe;
import X.Iof;
import X.Iqi;
import X.Iql;
import X.Irz;
import X.Jel;
import X.Ju7;
import X.Q01;
import X.QJZ;
import X.QJa;
import X.QJb;
import X.RqG;
import X.Vuz;
import X.Yoq;
import X.csz;
import X.fum;
import X.gNq;
import android.content.Context;
import android.net.Uri;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.photobucket.data.MomentImage;
import com.facebook.messaging.photobucket.data.SavedMoment;
import com.facebook.messaging.photobucket.repository.MomentRepositoryImpl;
import com.facebook.messaging.photobucket.upload.PhotoBucketMediaSendService;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.photobucket.edit.EditMomentViewModel$saveMoment$3", f = "EditMomentViewModel.kt", l = {333}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class EditMomentViewModel$saveMoment$3 extends Vuz implements fum {
    public final /* synthetic */ SavedMoment $currentMoment;
    public final /* synthetic */ int $editInstanceKey;
    public final /* synthetic */ String $editedTitle;
    public final /* synthetic */ boolean $hasMutationWork;
    public final /* synthetic */ boolean $hasNameChange;
    public final /* synthetic */ List $pendingPhotos;
    public final /* synthetic */ Set $pendingRemovals;
    public long J$0;
    public int label;
    public final /* synthetic */ Hw6 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public EditMomentViewModel$saveMoment$3(SavedMoment savedMoment, Hw6 hw6, String str, List list, Set set, 5Bx r7, int i, boolean z, boolean z2) {
        super(2, r7);
        this.$pendingPhotos = list;
        this.this$0 = hw6;
        this.$editInstanceKey = i;
        this.$currentMoment = savedMoment;
        this.$editedTitle = str;
        this.$hasMutationWork = z;
        this.$hasNameChange = z2;
        this.$pendingRemovals = set;
    }

    public final 5Bx create(Object obj, 5Bx r12) {
        List list = this.$pendingPhotos;
        Hw6 hw6 = this.this$0;
        int i = this.$editInstanceKey;
        return new EditMomentViewModel$saveMoment$3(this.$currentMoment, hw6, this.$editedTitle, list, this.$pendingRemovals, r12, i, this.$hasMutationWork, this.$hasNameChange);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0247  */
    /* JADX WARN: Code duplicated, block: B:101:0x0248 A[Catch: all -> 0x02b3, TryCatch #0 {all -> 0x02b3, blocks: (B:74:0x01d4, B:76:0x01e1, B:78:0x01e8, B:80:0x01ec, B:83:0x01f2, B:87:0x0208, B:89:0x0210, B:92:0x021a, B:95:0x0230, B:102:0x024b, B:103:0x024d, B:105:0x0256, B:107:0x025a, B:121:0x02a7, B:101:0x0248, B:108:0x025d, B:109:0x0263, B:111:0x0269, B:112:0x0281, B:114:0x0287, B:116:0x0295, B:117:0x0299, B:118:0x029d, B:120:0x02a3, B:91:0x0214, B:94:0x022e, B:82:0x01f0, B:84:0x0201), top: B:175:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0269 A[Catch: all -> 0x02b3, TryCatch #0 {all -> 0x02b3, blocks: (B:74:0x01d4, B:76:0x01e1, B:78:0x01e8, B:80:0x01ec, B:83:0x01f2, B:87:0x0208, B:89:0x0210, B:92:0x021a, B:95:0x0230, B:102:0x024b, B:103:0x024d, B:105:0x0256, B:107:0x025a, B:121:0x02a7, B:101:0x0248, B:108:0x025d, B:109:0x0263, B:111:0x0269, B:112:0x0281, B:114:0x0287, B:116:0x0295, B:117:0x0299, B:118:0x029d, B:120:0x02a3, B:91:0x0214, B:94:0x022e, B:82:0x01f0, B:84:0x0201), top: B:175:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0287 A[Catch: all -> 0x02b3, TryCatch #0 {all -> 0x02b3, blocks: (B:74:0x01d4, B:76:0x01e1, B:78:0x01e8, B:80:0x01ec, B:83:0x01f2, B:87:0x0208, B:89:0x0210, B:92:0x021a, B:95:0x0230, B:102:0x024b, B:103:0x024d, B:105:0x0256, B:107:0x025a, B:121:0x02a7, B:101:0x0248, B:108:0x025d, B:109:0x0263, B:111:0x0269, B:112:0x0281, B:114:0x0287, B:116:0x0295, B:117:0x0299, B:118:0x029d, B:120:0x02a3, B:91:0x0214, B:94:0x022e, B:82:0x01f0, B:84:0x0201), top: B:175:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0295 A[Catch: all -> 0x02b3, TryCatch #0 {all -> 0x02b3, blocks: (B:74:0x01d4, B:76:0x01e1, B:78:0x01e8, B:80:0x01ec, B:83:0x01f2, B:87:0x0208, B:89:0x0210, B:92:0x021a, B:95:0x0230, B:102:0x024b, B:103:0x024d, B:105:0x0256, B:107:0x025a, B:121:0x02a7, B:101:0x0248, B:108:0x025d, B:109:0x0263, B:111:0x0269, B:112:0x0281, B:114:0x0287, B:116:0x0295, B:117:0x0299, B:118:0x029d, B:120:0x02a3, B:91:0x0214, B:94:0x022e, B:82:0x01f0, B:84:0x0201), top: B:175:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x02a7 A[Catch: all -> 0x02b3, TryCatch #0 {all -> 0x02b3, blocks: (B:74:0x01d4, B:76:0x01e1, B:78:0x01e8, B:80:0x01ec, B:83:0x01f2, B:87:0x0208, B:89:0x0210, B:92:0x021a, B:95:0x0230, B:102:0x024b, B:103:0x024d, B:105:0x0256, B:107:0x025a, B:121:0x02a7, B:101:0x0248, B:108:0x025d, B:109:0x0263, B:111:0x0269, B:112:0x0281, B:114:0x0287, B:116:0x0295, B:117:0x0299, B:118:0x029d, B:120:0x02a3, B:91:0x0214, B:94:0x022e, B:82:0x01f0, B:84:0x0201), top: B:175:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x02ad A[LOOP:5: B:122:0x02ab->B:123:0x02ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:129:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:131:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:133:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:135:0x02ec A[LOOP:8: B:134:0x02ea->B:135:0x02ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:136:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:140:0x0301 A[Catch: all -> 0x0335, TryCatch #2 {all -> 0x0335, blocks: (B:138:0x02f7, B:140:0x0301, B:141:0x030b, B:143:0x0311, B:146:0x0322, B:147:0x0326), top: B:177:0x02f7 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0311 A[Catch: all -> 0x0335, TryCatch #2 {all -> 0x0335, blocks: (B:138:0x02f7, B:140:0x0301, B:141:0x030b, B:143:0x0311, B:146:0x0322, B:147:0x0326), top: B:177:0x02f7 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0321  */
    /* JADX WARN: Code duplicated, block: B:149:0x032b A[LOOP:10: B:148:0x0329->B:149:0x032b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:156:0x0342  */
    /* JADX WARN: Code duplicated, block: B:163:0x037d  */
    /* JADX WARN: Code duplicated, block: B:164:0x039c  */
    /* JADX WARN: Code duplicated, block: B:185:0x02a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x0299 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0322 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x013b A[LOOP:1: B:46:0x0135->B:48:0x013b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x0180  */
    /* JADX WARN: Code duplicated, block: B:54:0x0188  */
    /* JADX WARN: Code duplicated, block: B:56:0x018c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0198  */
    /* JADX WARN: Code duplicated, block: B:66:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c2 A[LOOP:2: B:67:0x01c0->B:68:0x01c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:71:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e1 A[Catch: all -> 0x02b3, TryCatch #0 {all -> 0x02b3, blocks: (B:74:0x01d4, B:76:0x01e1, B:78:0x01e8, B:80:0x01ec, B:83:0x01f2, B:87:0x0208, B:89:0x0210, B:92:0x021a, B:95:0x0230, B:102:0x024b, B:103:0x024d, B:105:0x0256, B:107:0x025a, B:121:0x02a7, B:101:0x0248, B:108:0x025d, B:109:0x0263, B:111:0x0269, B:112:0x0281, B:114:0x0287, B:116:0x0295, B:117:0x0299, B:118:0x029d, B:120:0x02a3, B:91:0x0214, B:94:0x022e, B:82:0x01f0, B:84:0x0201), top: B:175:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01e8 A[Catch: all -> 0x02b3, TryCatch #0 {all -> 0x02b3, blocks: (B:74:0x01d4, B:76:0x01e1, B:78:0x01e8, B:80:0x01ec, B:83:0x01f2, B:87:0x0208, B:89:0x0210, B:92:0x021a, B:95:0x0230, B:102:0x024b, B:103:0x024d, B:105:0x0256, B:107:0x025a, B:121:0x02a7, B:101:0x0248, B:108:0x025d, B:109:0x0263, B:111:0x0269, B:112:0x0281, B:114:0x0287, B:116:0x0295, B:117:0x0299, B:118:0x029d, B:120:0x02a3, B:91:0x0214, B:94:0x022e, B:82:0x01f0, B:84:0x0201), top: B:175:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01f0 A[Catch: all -> 0x02b3, TryCatch #0 {all -> 0x02b3, blocks: (B:74:0x01d4, B:76:0x01e1, B:78:0x01e8, B:80:0x01ec, B:83:0x01f2, B:87:0x0208, B:89:0x0210, B:92:0x021a, B:95:0x0230, B:102:0x024b, B:103:0x024d, B:105:0x0256, B:107:0x025a, B:121:0x02a7, B:101:0x0248, B:108:0x025d, B:109:0x0263, B:111:0x0269, B:112:0x0281, B:114:0x0287, B:116:0x0295, B:117:0x0299, B:118:0x029d, B:120:0x02a3, B:91:0x0214, B:94:0x022e, B:82:0x01f0, B:84:0x0201), top: B:175:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0201 A[Catch: all -> 0x02b3, TRY_LEAVE, TryCatch #0 {all -> 0x02b3, blocks: (B:74:0x01d4, B:76:0x01e1, B:78:0x01e8, B:80:0x01ec, B:83:0x01f2, B:87:0x0208, B:89:0x0210, B:92:0x021a, B:95:0x0230, B:102:0x024b, B:103:0x024d, B:105:0x0256, B:107:0x025a, B:121:0x02a7, B:101:0x0248, B:108:0x025d, B:109:0x0263, B:111:0x0269, B:112:0x0281, B:114:0x0287, B:116:0x0295, B:117:0x0299, B:118:0x029d, B:120:0x02a3, B:91:0x0214, B:94:0x022e, B:82:0x01f0, B:84:0x0201), top: B:175:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0208 A[Catch: all -> 0x02b3, TRY_ENTER, TryCatch #0 {all -> 0x02b3, blocks: (B:74:0x01d4, B:76:0x01e1, B:78:0x01e8, B:80:0x01ec, B:83:0x01f2, B:87:0x0208, B:89:0x0210, B:92:0x021a, B:95:0x0230, B:102:0x024b, B:103:0x024d, B:105:0x0256, B:107:0x025a, B:121:0x02a7, B:101:0x0248, B:108:0x025d, B:109:0x0263, B:111:0x0269, B:112:0x0281, B:114:0x0287, B:116:0x0295, B:117:0x0299, B:118:0x029d, B:120:0x02a3, B:91:0x0214, B:94:0x022e, B:82:0x01f0, B:84:0x0201), top: B:175:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0214 A[Catch: all -> 0x02b3, TryCatch #0 {all -> 0x02b3, blocks: (B:74:0x01d4, B:76:0x01e1, B:78:0x01e8, B:80:0x01ec, B:83:0x01f2, B:87:0x0208, B:89:0x0210, B:92:0x021a, B:95:0x0230, B:102:0x024b, B:103:0x024d, B:105:0x0256, B:107:0x025a, B:121:0x02a7, B:101:0x0248, B:108:0x025d, B:109:0x0263, B:111:0x0269, B:112:0x0281, B:114:0x0287, B:116:0x0295, B:117:0x0299, B:118:0x029d, B:120:0x02a3, B:91:0x0214, B:94:0x022e, B:82:0x01f0, B:84:0x0201), top: B:175:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x022e A[Catch: all -> 0x02b3, TRY_ENTER, TryCatch #0 {all -> 0x02b3, blocks: (B:74:0x01d4, B:76:0x01e1, B:78:0x01e8, B:80:0x01ec, B:83:0x01f2, B:87:0x0208, B:89:0x0210, B:92:0x021a, B:95:0x0230, B:102:0x024b, B:103:0x024d, B:105:0x0256, B:107:0x025a, B:121:0x02a7, B:101:0x0248, B:108:0x025d, B:109:0x0263, B:111:0x0269, B:112:0x0281, B:114:0x0287, B:116:0x0295, B:117:0x0299, B:118:0x029d, B:120:0x02a3, B:91:0x0214, B:94:0x022e, B:82:0x01f0, B:84:0x0201), top: B:175:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0242 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0244  */
    public final Object invokeSuspend(Object obj) {
        Object value;
        RqG rqGA0h;
        int i;
        Integer num;
        String message;
        ArrayList arrayListA02;
        Iterator it;
        SavedMoment savedMomentA01;
        String strA0f;
        Hw6 hw6;
        String str;
        int length;
        Ju7 ju7;
        ReentrantReadWriteLock reentrantReadWriteLock;
        ReentrantReadWriteLock.ReadLock lock;
        int i2;
        int readHoldCount;
        ReentrantReadWriteLock.WriteLock writeLockA19;
        ConcurrentHashMap concurrentHashMap;
        gNq gnq;
        ArrayList arrayListA03;
        int i3;
        Yoq yoq;
        Object value2;
        SavedMoment savedMoment;
        String str2;
        List list;
        ReentrantReadWriteLock reentrantReadWriteLock2;
        ReentrantReadWriteLock.ReadLock lock2;
        int i4;
        int readHoldCount2;
        ReentrantReadWriteLock.WriteLock writeLockA110;
        String str3;
        Iqi iqi;
        Ioe ioe;
        Iod iod;
        Iqi iqi2;
        Map map;
        Iqi iqi3;
        ConcurrentHashMap concurrentHashMap2;
        Iterator itA15;
        String strA0p;
        gNq gnq2;
        List<SavedMoment> list2;
        ArrayList arrayListA04;
        Ioe ioe2;
        Iqi iqi4;
        Iod iod2;
        List listA1O;
        Ioe ioe3;
        String str4;
        int i5;
        Object value3;
        Iql iqlA03;
        boolean z;
        Object objA00 = obj;
        1HI r8 = 1HI.A02;
        int i6 = this.label;
        try {
            if (i6 == 0) {
                04M.A01(objA00);
                if (this.$pendingPhotos.isEmpty()) {
                    List list3 = this.$pendingPhotos;
                    arrayListA02 = 39B.A02(list3);
                    it = list3.iterator();
                    while (it.hasNext()) {
                        Uri uri = ((IoH) it.next()).A01;
                        arrayListA02.add(new MomentImage(0SF.A0V(4HV.A00(749), uri.hashCode()), uri.toString(), (String) null, (String) null, (String) null, (String) null, 0, 0, true));
                    }
                    SavedMoment savedMoment2 = this.$currentMoment;
                    savedMomentA01 = SavedMoment.A01(savedMoment2, (String) null, this.$editedTitle, (String) null, QJb.A1D(arrayListA02, savedMoment2.A08), 8155);
                    if (this.$hasMutationWork) {
                        strA0f = 18l.A0f();
                    } else {
                        strA0f = null;
                    }
                    hw6 = this.this$0;
                    if (strA0f != null) {
                        savedMoment = hw6.A08;
                        if (savedMoment != null) {
                            Ju7 ju8 = (Ju7) 19I.A0F(hw6.A06);
                            if (this.$hasNameChange) {
                                str2 = this.$editedTitle;
                            } else {
                                str2 = null;
                            }
                            if (this.$pendingRemovals.isEmpty() || !this.$pendingPhotos.isEmpty()) {
                                list = savedMomentA01.A08;
                            } else {
                                list = null;
                            }
                            csz.A0q(savedMoment, 0);
                            reentrantReadWriteLock2 = ju8.A04;
                            lock2 = reentrantReadWriteLock2.readLock();
                            i4 = 0;
                            if (reentrantReadWriteLock2.getWriteHoldCount() == 0) {
                                readHoldCount2 = reentrantReadWriteLock2.getReadHoldCount();
                                for (i5 = 0; i5 < readHoldCount2; i5++) {
                                    lock2.unlock();
                                }
                            } else {
                                readHoldCount2 = 0;
                            }
                            writeLockA110 = 18k.A19(reentrantReadWriteLock2);
                            try {
                                Map map2 = ju8.A00;
                                str3 = savedMoment.A03;
                                iqi = (Iqi) map2.get(str3);
                                if (iqi == null) {
                                    iqi = new Iqi((Iod) null, (Ioe) null);
                                }
                                if (str2 != null) {
                                    ioe3 = iqi.A01;
                                    if (ioe3 != null || (str4 = ioe3.A00) == null) {
                                        str4 = savedMoment.A06;
                                    }
                                    csz.A0f(str4);
                                    ioe = new Ioe();
                                    ioe.A01 = strA0f;
                                    ioe.A02 = str2;
                                    ioe.A00 = str4;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    ioe = iqi.A01;
                                }
                                if (list != null) {
                                    List listA1O2 = QJb.A1O(list);
                                    iod2 = iqi.A00;
                                    if (iod2 != null || (listA1O = iod2.A01) == null) {
                                        listA1O = QJb.A1O(savedMoment.A08);
                                    }
                                    csz.A0q(listA1O2, 1);
                                    csz.A0f(listA1O);
                                    iod = new Iod();
                                    iod.A00 = strA0f;
                                    iod.A02 = listA1O2;
                                    iod.A01 = listA1O;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    iod = iqi.A00;
                                }
                                iqi2 = new Iqi(iod, ioe);
                                map2.put(str3, iqi2);
                                map = ju8.A01;
                                iqi3 = (Iqi) map.get(str3);
                                if (iqi3 != null) {
                                    if (str2 != null) {
                                        ioe2 = null;
                                    } else {
                                        ioe2 = iqi3.A01;
                                    }
                                    iqi4 = new Iqi(list == null ? iqi3.A00 : null, ioe2);
                                    if (iqi4.A01 == null || iqi4.A00 != null) {
                                        map.put(str3, iqi4);
                                    } else {
                                        map.remove(str3);
                                    }
                                }
                                concurrentHashMap2 = ju8.A02;
                                itA15 = 001.A15(concurrentHashMap2);
                                while (itA15.hasNext()) {
                                    Map.Entry entryA1A = 001.A1A(itA15);
                                    strA0p = 001.A0p(entryA1A);
                                    gnq2 = (gNq) entryA1A.getValue();
                                    list2 = gnq2.A02;
                                    arrayListA04 = 39B.A02(list2);
                                    for (SavedMoment savedMomentA00 : list2) {
                                        if (csz.areEqual(savedMomentA00.A03, str3)) {
                                            savedMomentA00 = iqi2.A00(savedMomentA00);
                                        }
                                        arrayListA04.add(savedMomentA00);
                                    }
                                    if (!arrayListA04.equals(list2)) {
                                        gNq.A00(gnq2, strA0p, concurrentHashMap2, arrayListA04);
                                    }
                                }
                                while (i4 < readHoldCount2) {
                                    lock2.lock();
                                    i4++;
                                }
                                writeLockA110.unlock();
                            } catch (Throwable th) {
                                while (i4 < readHoldCount2) {
                                    lock2.lock();
                                    i4++;
                                }
                                writeLockA110.unlock();
                                throw th;
                            }
                        }
                    } else {
                        MomentRepositoryImpl momentRepositoryImpl = (MomentRepositoryImpl) 19I.A0F(hw6.A04);
                        str = savedMomentA01.A07;
                        length = str.length();
                        ju7 = (Ju7) 19I.A0F(momentRepositoryImpl.A02);
                        if (length > 0) {
                            reentrantReadWriteLock = ju7.A04;
                            lock = reentrantReadWriteLock.readLock();
                            i2 = 0;
                            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                                readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                                for (i3 = 0; i3 < readHoldCount; i3++) {
                                    lock.unlock();
                                }
                            } else {
                                readHoldCount = 0;
                            }
                            writeLockA19 = 18k.A19(reentrantReadWriteLock);
                            try {
                                concurrentHashMap = ju7.A02;
                                gnq = (gNq) concurrentHashMap.get(str);
                                if (gnq != null) {
                                    List<SavedMoment> list4 = gnq.A02;
                                    arrayListA03 = 39B.A02(list4);
                                    for (SavedMoment savedMoment3 : list4) {
                                        if (csz.areEqual(savedMoment3.A03, savedMomentA01.A03)) {
                                            savedMoment3 = savedMomentA01;
                                        }
                                        arrayListA03.add(savedMoment3);
                                    }
                                    gNq.A00(gnq, str, concurrentHashMap, arrayListA03);
                                }
                                while (i2 < readHoldCount) {
                                    lock.lock();
                                    i2++;
                                }
                                writeLockA19.unlock();
                            } catch (Throwable th2) {
                                while (i2 < readHoldCount) {
                                    lock.lock();
                                    i2++;
                                }
                                writeLockA19.unlock();
                                throw th2;
                            }
                        } else {
                            ju7.A02(savedMomentA01);
                        }
                    }
                    yoq = this.this$0.A0C;
                    do {
                        value2 = yoq.getValue();
                    } while (!yoq.AYl(value2, Iql.A01(savedMomentA01, (Iql) value2, (Integer) null, QJa.A00, (Map) null, QJZ.A00, 7846, true)));
                    Irz irz = new Irz();
                    irz.A00 = savedMomentA01;
                    irz.A01 = strA0f;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Jel.A00.G16(irz);
                    if (this.$hasMutationWork) {
                        1G9.A07(new Q01(this.$currentMoment, this.this$0, this.$editedTitle, strA0f, this.$pendingRemovals, (5Bx) null, this.$editInstanceKey, this.$hasNameChange), 1EX.A08());
                    } else {
                        RqG.A01(HqC.A0h(this.this$0.A07), 475542351, this.$editInstanceKey);
                    }
                } else {
                    Long lA0w = 7Br.A0w(18k.A0J(18l.A0M(this.this$0.A03), 72624259140093981L));
                    if (lA0w.longValue() <= 0) {
                        lA0w = null;
                    }
                    long jLongValue = lA0w != null ? lA0w.longValue() : 52428800L;
                    HqC.A0h(this.this$0.A07).A05(this.$editInstanceKey, "edit_upload_photos_start");
                    PhotoBucketMediaSendService photoBucketMediaSendService = PhotoBucketMediaSendService.A01;
                    Hw6 hw7 = this.this$0;
                    Context context = hw7.A02;
                    List list5 = this.$pendingPhotos;
                    String str5 = this.$currentMoment.A03;
                    long j = hw7.A00;
                    this.J$0 = jLongValue;
                    this.label = 1;
                    objA00 = photoBucketMediaSendService.A00(context, str5, list5, this, jLongValue, j);
                    if (objA00 == r8) {
                        return r8;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i6 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA00);
            Iof iof = (Iof) objA00;
            HqC.A0h(this.this$0.A07).A05(this.$editInstanceKey, "edit_upload_photos_end");
            Yoq yoq2 = this.this$0.A0C;
            do {
                value3 = yoq2.getValue();
                Iql iql = (Iql) value3;
                csz.A0q(iql, 0);
                csz.A0q(iof, 1);
                int i7 = iof.A00;
                if (i7 == 0 && iof.A01 == 0) {
                    iqlA03 = Iql.A03(iql, (Integer) null, QJa.A00, 8047);
                } else {
                    QJa qJa = iql.A03;
                    if (i7 != qJa.size()) {
                        qJa = QJa.A00;
                    }
                    iqlA03 = Iql.A03(iql, 2132034799, qJa, 3887);
                }
            } while (!yoq2.AYl(value3, iqlA03));
            if (iof.A00 == 0) {
                z = iof.A01 == 0;
            }
            if (!z) {
                0sS.A0E("EditMomentViewModel", 002.A0N("Photo upload had failures: ", iof));
                rqGA0h = HqC.A0h(this.this$0.A07);
                i = this.$editInstanceKey;
                num = 0Rv.A0j;
                message = "upload_partial_failure";
                rqGA0h.A0D(num, message, 475542351, i);
                return Unit.INSTANCE;
            }
            B7e b7eA0g = HqC.A0g(this.this$0.A05);
            B7g b7gA00 = Hw6.A00(this.$currentMoment);
            Hw6 hw8 = this.this$0;
            b7eA0g.A0C(b7gA00, hw8.A0B, hw8.A00, 2L);
            List list6 = this.$pendingPhotos;
            arrayListA02 = 39B.A02(list6);
            it = list6.iterator();
            while (it.hasNext()) {
                Uri uri2 = ((IoH) it.next()).A01;
                arrayListA02.add(new MomentImage(0SF.A0V(4HV.A00(749), uri2.hashCode()), uri2.toString(), (String) null, (String) null, (String) null, (String) null, 0, 0, true));
            }
            SavedMoment savedMoment4 = this.$currentMoment;
            savedMomentA01 = SavedMoment.A01(savedMoment4, (String) null, this.$editedTitle, (String) null, QJb.A1D(arrayListA02, savedMoment4.A08), 8155);
            if (this.$hasMutationWork) {
                strA0f = 18l.A0f();
            } else {
                strA0f = null;
            }
            hw6 = this.this$0;
            if (strA0f != null) {
                savedMoment = hw6.A08;
                if (savedMoment != null) {
                    Ju7 ju9 = (Ju7) 19I.A0F(hw6.A06);
                    if (this.$hasNameChange) {
                        str2 = this.$editedTitle;
                    } else {
                        str2 = null;
                    }
                    if (this.$pendingRemovals.isEmpty()) {
                        list = savedMomentA01.A08;
                    } else {
                        list = savedMomentA01.A08;
                    }
                    csz.A0q(savedMoment, 0);
                    reentrantReadWriteLock2 = ju9.A04;
                    lock2 = reentrantReadWriteLock2.readLock();
                    i4 = 0;
                    if (reentrantReadWriteLock2.getWriteHoldCount() == 0) {
                        readHoldCount2 = reentrantReadWriteLock2.getReadHoldCount();
                        while (i5 < readHoldCount2) {
                            lock2.unlock();
                        }
                    } else {
                        readHoldCount2 = 0;
                    }
                    writeLockA110 = 18k.A19(reentrantReadWriteLock2);
                    Map map3 = ju9.A00;
                    str3 = savedMoment.A03;
                    iqi = (Iqi) map3.get(str3);
                    if (iqi == null) {
                        iqi = new Iqi((Iod) null, (Ioe) null);
                    }
                    if (str2 != null) {
                        ioe3 = iqi.A01;
                        if (ioe3 != null) {
                            str4 = savedMoment.A06;
                        } else {
                            str4 = savedMoment.A06;
                        }
                        csz.A0f(str4);
                        ioe = new Ioe();
                        ioe.A01 = strA0f;
                        ioe.A02 = str2;
                        ioe.A00 = str4;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        ioe = iqi.A01;
                    }
                    if (list != null) {
                        List listA1O3 = QJb.A1O(list);
                        iod2 = iqi.A00;
                        if (iod2 != null) {
                            listA1O = QJb.A1O(savedMoment.A08);
                        } else {
                            listA1O = QJb.A1O(savedMoment.A08);
                        }
                        csz.A0q(listA1O3, 1);
                        csz.A0f(listA1O);
                        iod = new Iod();
                        iod.A00 = strA0f;
                        iod.A02 = listA1O3;
                        iod.A01 = listA1O;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        iod = iqi.A00;
                    }
                    iqi2 = new Iqi(iod, ioe);
                    map3.put(str3, iqi2);
                    map = ju9.A01;
                    iqi3 = (Iqi) map.get(str3);
                    if (iqi3 != null) {
                        if (str2 != null) {
                            ioe2 = null;
                        } else {
                            ioe2 = iqi3.A01;
                        }
                        iqi4 = new Iqi(list == null ? iqi3.A00 : null, ioe2);
                        if (iqi4.A01 == null) {
                            map.put(str3, iqi4);
                        } else {
                            map.put(str3, iqi4);
                        }
                    }
                    concurrentHashMap2 = ju9.A02;
                    itA15 = 001.A15(concurrentHashMap2);
                    while (itA15.hasNext()) {
                        Map.Entry entryA1A2 = 001.A1A(itA15);
                        strA0p = 001.A0p(entryA1A2);
                        gnq2 = (gNq) entryA1A2.getValue();
                        list2 = gnq2.A02;
                        arrayListA04 = 39B.A02(list2);
                        while (r15.hasNext()) {
                            if (csz.areEqual(savedMomentA00.A03, str3)) {
                                savedMomentA00 = iqi2.A00(savedMomentA00);
                            }
                            arrayListA04.add(savedMomentA00);
                        }
                        if (!arrayListA04.equals(list2)) {
                            gNq.A00(gnq2, strA0p, concurrentHashMap2, arrayListA04);
                        }
                    }
                    while (i4 < readHoldCount2) {
                        lock2.lock();
                        i4++;
                    }
                    writeLockA110.unlock();
                }
                return Unit.INSTANCE;
            }
            MomentRepositoryImpl momentRepositoryImpl2 = (MomentRepositoryImpl) 19I.A0F(hw6.A04);
            str = savedMomentA01.A07;
            length = str.length();
            ju7 = (Ju7) 19I.A0F(momentRepositoryImpl2.A02);
            if (length > 0) {
                reentrantReadWriteLock = ju7.A04;
                lock = reentrantReadWriteLock.readLock();
                i2 = 0;
                if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                    readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                    while (i3 < readHoldCount) {
                        lock.unlock();
                    }
                } else {
                    readHoldCount = 0;
                }
                writeLockA19 = 18k.A19(reentrantReadWriteLock);
                concurrentHashMap = ju7.A02;
                gnq = (gNq) concurrentHashMap.get(str);
                if (gnq != null) {
                    List<SavedMoment> list7 = gnq.A02;
                    arrayListA03 = 39B.A02(list7);
                    while (r7.hasNext()) {
                        if (csz.areEqual(savedMoment3.A03, savedMomentA01.A03)) {
                            savedMoment3 = savedMomentA01;
                        }
                        arrayListA03.add(savedMoment3);
                    }
                    gNq.A00(gnq, str, concurrentHashMap, arrayListA03);
                }
                while (i2 < readHoldCount) {
                    lock.lock();
                    i2++;
                }
                writeLockA19.unlock();
            } else {
                ju7.A02(savedMomentA01);
            }
            yoq = this.this$0.A0C;
            do {
                value2 = yoq.getValue();
            } while (!yoq.AYl(value2, Iql.A01(savedMomentA01, (Iql) value2, (Integer) null, QJa.A00, (Map) null, QJZ.A00, 7846, true)));
            Irz irz2 = new Irz();
            irz2.A00 = savedMomentA01;
            irz2.A01 = strA0f;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            Jel.A00.G16(irz2);
            if (this.$hasMutationWork) {
                1G9.A07(new Q01(this.$currentMoment, this.this$0, this.$editedTitle, strA0f, this.$pendingRemovals, (5Bx) null, this.$editInstanceKey, this.$hasNameChange), 1EX.A08());
            } else {
                RqG.A01(HqC.A0h(this.this$0.A07), 475542351, this.$editInstanceKey);
            }
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            HqC.A0h(this.this$0.A07).A0D(0Rv.A0Y, "upload_cancelled", 475542351, this.$editInstanceKey);
            throw e;
        } catch (Exception e2) {
            0sS.A0H("EditMomentViewModel", "Photo upload threw exception", e2);
            Yoq yoq3 = this.this$0.A0C;
            do {
                value = yoq3.getValue();
            } while (!yoq3.AYl(value, Iql.A03((Iql) value, 7Br.A0v(2132034799), (List) null, 3903)));
            rqGA0h = HqC.A0h(this.this$0.A07);
            i = this.$editInstanceKey;
            num = 0Rv.A0j;
            message = e2.getMessage();
            if (message == null) {
                message = "upload_threw";
            }
        }
    }
}
