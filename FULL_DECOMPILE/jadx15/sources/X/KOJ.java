package X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.sharedcontent.plugins.files.tabcontent.DownloadFileDialogFragment;
import com.facebook.messaging.sharedcontent.plugins.files.tabcontent.SharedFilesTabContentImplementation;
import com.facebook.ui.media.attachments.model.MediaResource;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KOJ implements Hn3 {
    public final /* synthetic */ 92e A00;

    public KOJ(92e r1) {
        this.A00 = r1;
    }

    public void EOO() {
        92e r1 = this.A00;
        Jip jip = r1.A00;
        Parcelable parcelable = r1.A02;
        csz.A0n(parcelable);
        SharedFilesTabContentImplementation sharedFilesTabContentImplementation = jip.A00.A00;
        Parcelable parcelable2 = sharedFilesTabContentImplementation.A0B;
        csz.A0n(parcelable2);
        DownloadFileDialogFragment downloadFileDialogFragment = new DownloadFileDialogFragment();
        Bundle bundleA06 = 001.A06();
        bundleA06.putParcelable("thread_key_data_key", parcelable2);
        bundleA06.putParcelable("file_key", parcelable);
        downloadFileDialogFragment.setArguments(bundleA06);
        downloadFileDialogFragment.A1L(sharedFilesTabContentImplementation.A00, "download_file_dialog");
        sharedFilesTabContentImplementation.A0D.A0E(sharedFilesTabContentImplementation.A02, SharedFilesTabContentImplementation.A0G);
    }

    public void EOQ() {
        92e r1 = this.A00;
        Jip jip = r1.A00;
        MediaResource mediaResource = r1.A02;
        csz.A0n(mediaResource);
        SharedFilesTabContentImplementation sharedFilesTabContentImplementation = jip.A00.A00;
        ((Cu5) 19I.A0F(sharedFilesTabContentImplementation.A06)).A01(JHM.A0c, sharedFilesTabContentImplementation.A02, sharedFilesTabContentImplementation.A0B, mediaResource);
    }
}
