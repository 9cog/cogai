.class public final Lhlx;
.super Lhmw;
.source "PG"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;

.field static final a:[Lcom/google/android/gms/common/api/Scope;

.field static final b:[Lhiv;


# instance fields
.field final c:I

.field final d:I

.field final e:I

.field f:Ljava/lang/String;

.field g:Landroid/os/IBinder;

.field h:[Lcom/google/android/gms/common/api/Scope;

.field i:Landroid/os/Bundle;

.field j:Landroid/accounts/Account;

.field k:[Lhiv;

.field l:[Lhiv;

.field m:Z

.field n:I

.field o:Z

.field public p:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lhly;

    .line 2
    .line 3
    invoke-direct {v0}, Lhly;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lhlx;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    new-array v1, v0, [Lcom/google/android/gms/common/api/Scope;

    .line 10
    .line 11
    sput-object v1, Lhlx;->a:[Lcom/google/android/gms/common/api/Scope;

    .line 12
    .line 13
    new-array v0, v0, [Lhiv;

    .line 14
    .line 15
    sput-object v0, Lhlx;->b:[Lhiv;

    .line 16
    .line 17
    return-void
    .line 18
.end method

.method public constructor <init>(IIILjava/lang/String;Landroid/os/IBinder;[Lcom/google/android/gms/common/api/Scope;Landroid/os/Bundle;Landroid/accounts/Account;[Lhiv;[Lhiv;ZIZLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lhmw;-><init>()V

    if-nez p6, :cond_0

    sget-object p6, Lhlx;->a:[Lcom/google/android/gms/common/api/Scope;

    :cond_0
    if-nez p7, :cond_1

    new-instance p7, Landroid/os/Bundle;

    invoke-direct {p7}, Landroid/os/Bundle;-><init>()V

    :cond_1
    if-nez p9, :cond_2

    sget-object p9, Lhlx;->b:[Lhiv;

    :cond_2
    if-nez p10, :cond_3

    sget-object p10, Lhlx;->b:[Lhiv;

    :cond_3
    iput p1, p0, Lhlx;->c:I

    iput p2, p0, Lhlx;->d:I

    iput p3, p0, Lhlx;->e:I

    .line 2
    const-string p2, "com.google.android.gms"

    invoke-virtual {p2, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_4

    iput-object p2, p0, Lhlx;->f:Ljava/lang/String;

    goto :goto_0

    .line 3
    :cond_4
    iput-object p4, p0, Lhlx;->f:Ljava/lang/String;

    :goto_0
    const/4 p2, 0x2

    if-ge p1, p2, :cond_7

    const/4 p1, 0x0

    if-eqz p5, :cond_6

    .line 4
    const-string p3, "com.google.android.gms.common.internal.IAccountAccessor"

    .line 5
    invoke-interface {p5, p3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p3

    instance-of p4, p3, Lhmh;

    if-eqz p4, :cond_5

    .line 6
    check-cast p3, Lhmh;

    goto :goto_1

    .line 7
    :cond_5
    new-instance p3, Lhmh;

    invoke-direct {p3, p5}, Lhmh;-><init>(Landroid/os/IBinder;)V

    :goto_1
    if-eqz p3, :cond_6

    .line 8
    invoke-static {}, Landroid/os/Binder;->clearCallingIdentity()J

    move-result-wide p4

    .line 9
    :try_start_0
    invoke-virtual {p3}, Lbjo;->a()Landroid/os/Parcel;

    move-result-object p8

    .line 10
    invoke-virtual {p3, p2, p8}, Lbjo;->y(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object p2

    sget-object p3, Landroid/accounts/Account;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 11
    invoke-static {p2, p3}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p3

    check-cast p3, Landroid/accounts/Account;

    .line 12
    invoke-virtual {p2}, Landroid/os/Parcel;->recycle()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    invoke-static {p4, p5}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    move-object p1, p3

    goto :goto_3

    :catchall_0
    move-exception p0

    goto :goto_2

    :catch_0
    :try_start_1
    const-string p2, "AccountAccessor"

    const-string p3, "Remote account accessor probably died"

    .line 14
    invoke-static {p2, p3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    invoke-static {p4, p5}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    goto :goto_3

    :goto_2
    invoke-static {p4, p5}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 16
    throw p0

    .line 17
    :cond_6
    :goto_3
    iput-object p1, p0, Lhlx;->j:Landroid/accounts/Account;

    goto :goto_4

    :cond_7
    iput-object p5, p0, Lhlx;->g:Landroid/os/IBinder;

    iput-object p8, p0, Lhlx;->j:Landroid/accounts/Account;

    :goto_4
    iput-object p6, p0, Lhlx;->h:[Lcom/google/android/gms/common/api/Scope;

    iput-object p7, p0, Lhlx;->i:Landroid/os/Bundle;

    iput-object p9, p0, Lhlx;->k:[Lhiv;

    iput-object p10, p0, Lhlx;->l:[Lhiv;

    iput-boolean p11, p0, Lhlx;->m:Z

    iput p12, p0, Lhlx;->n:I

    iput-boolean p13, p0, Lhlx;->o:Z

    iput-object p14, p0, Lhlx;->p:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lhly;->a(Lhlx;Landroid/os/Parcel;I)V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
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
.end method
