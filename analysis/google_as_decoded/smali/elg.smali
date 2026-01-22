.class public final Lelg;
.super Lbjp;
.source "PG"

# interfaces
.implements Lelh;


# instance fields
.field final synthetic a:Lemj;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "com.google.android.apps.miphone.aiai.common.settings.service.IClearDataCallback"

    invoke-direct {p0, v0}, Lbjp;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lemj;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lelg;->a:Lemj;

    const-string p1, "com.google.android.apps.miphone.aiai.common.settings.service.IClearDataCallback"

    invoke-direct {p0, p1}, Lbjp;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final e(IZ)V
    .locals 4

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    sget-object p2, Lemj;->a:Llph;

    .line 4
    .line 5
    invoke-virtual {p2}, Llns;->h()Lloq;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    check-cast p2, Llpe;

    .line 10
    .line 11
    const-string v0, "onClearDataResult"

    .line 12
    .line 13
    const/16 v1, 0x2c

    .line 14
    .line 15
    const-string v2, "com/google/android/apps/miphone/aiai/common/settings/ui/ClearDataPresenterImpl$1"

    .line 16
    .line 17
    const-string v3, "ClearDataPresenterImpl.java"

    .line 18
    .line 19
    invoke-interface {p2, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Llpe;

    .line 24
    .line 25
    const-string v0, "Unable to clear data for area: %d"

    .line 26
    .line 27
    invoke-interface {p2, v0, p1}, Llpe;->t(Ljava/lang/String;I)V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object p0, p0, Lelg;->a:Lemj;

    .line 31
    .line 32
    iget-object p0, p0, Lemj;->i:Lemp;

    .line 33
    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0}, Lemp;->a()V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method protected final x(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    invoke-static {p2}, Lbjq;->f(Landroid/os/Parcel;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1, v1}, Lelg;->e(IZ)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 19
    .line 20
    .line 21
    return v0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method
