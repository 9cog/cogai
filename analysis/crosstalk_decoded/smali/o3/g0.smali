.class public final Lo3/g0;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lo3/g0;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final e:I

.field private final f:Landroid/os/IBinder;

.field private final g:Landroid/os/IBinder;

.field private final h:Landroid/app/PendingIntent;

.field private final i:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lo3/h0;

    invoke-direct {v0}, Lo3/h0;-><init>()V

    sput-object v0, Lo3/g0;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method constructor <init>(ILandroid/os/IBinder;Landroid/os/IBinder;Landroid/app/PendingIntent;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput p1, p0, Lo3/g0;->e:I

    iput-object p2, p0, Lo3/g0;->f:Landroid/os/IBinder;

    iput-object p3, p0, Lo3/g0;->g:Landroid/os/IBinder;

    iput-object p4, p0, Lo3/g0;->h:Landroid/app/PendingIntent;

    iput-object p5, p0, Lo3/g0;->i:Ljava/lang/String;

    return-void
.end method

.method public static b(Landroid/os/IInterface;Lt3/z;Ljava/lang/String;)Lo3/g0;
    .locals 7

    new-instance v6, Lo3/g0;

    if-nez p0, :cond_0

    const/4 p0, 0x0

    :cond_0
    move-object v2, p0

    const/4 v1, 0x2

    const/4 v4, 0x0

    move-object v0, v6

    move-object v3, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lo3/g0;-><init>(ILandroid/os/IBinder;Landroid/os/IBinder;Landroid/app/PendingIntent;Ljava/lang/String;)V

    return-object v6
.end method

.method public static c(Lo3/i1;)Lo3/g0;
    .locals 7

    new-instance v6, Lo3/g0;

    const/4 v1, 0x4

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, v6

    move-object v3, p0

    invoke-direct/range {v0 .. v5}, Lo3/g0;-><init>(ILandroid/os/IBinder;Landroid/os/IBinder;Landroid/app/PendingIntent;Ljava/lang/String;)V

    return-object v6
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    iget v0, p0, Lo3/g0;->e:I

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result v1

    const/4 v2, 0x1

    invoke-static {p1, v2, v0}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget-object v0, p0, Lo3/g0;->f:Landroid/os/IBinder;

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static {p1, v2, v0, v3}, Lc3/c;->h(Landroid/os/Parcel;ILandroid/os/IBinder;Z)V

    iget-object v0, p0, Lo3/g0;->g:Landroid/os/IBinder;

    const/4 v2, 0x3

    invoke-static {p1, v2, v0, v3}, Lc3/c;->h(Landroid/os/Parcel;ILandroid/os/IBinder;Z)V

    iget-object v0, p0, Lo3/g0;->h:Landroid/app/PendingIntent;

    const/4 v2, 0x4

    invoke-static {p1, v2, v0, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object p2, p0, Lo3/g0;->i:Ljava/lang/String;

    const/4 v0, 0x6

    invoke-static {p1, v0, p2, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    invoke-static {p1, v1}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
