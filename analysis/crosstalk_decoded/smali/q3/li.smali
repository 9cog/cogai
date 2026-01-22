.class public final Lq3/li;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lq3/li;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final e:Ljava/lang/String;

.field private final f:Ljava/lang/String;

.field private final g:Ljava/lang/String;

.field private final h:Ljava/lang/String;

.field private final i:Ljava/lang/String;

.field private final j:Lq3/ki;

.field private final k:Lq3/ki;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lq3/bj;

    invoke-direct {v0}, Lq3/bj;-><init>()V

    sput-object v0, Lq3/li;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq3/ki;Lq3/ki;)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput-object p1, p0, Lq3/li;->e:Ljava/lang/String;

    iput-object p2, p0, Lq3/li;->f:Ljava/lang/String;

    iput-object p3, p0, Lq3/li;->g:Ljava/lang/String;

    iput-object p4, p0, Lq3/li;->h:Ljava/lang/String;

    iput-object p5, p0, Lq3/li;->i:Ljava/lang/String;

    iput-object p6, p0, Lq3/li;->j:Lq3/ki;

    iput-object p7, p0, Lq3/li;->k:Lq3/ki;

    return-void
.end method


# virtual methods
.method public final b()Lq3/ki;
    .locals 1

    iget-object v0, p0, Lq3/li;->k:Lq3/ki;

    return-object v0
.end method

.method public final c()Lq3/ki;
    .locals 1

    iget-object v0, p0, Lq3/li;->j:Lq3/ki;

    return-object v0
.end method

.method public final d()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lq3/li;->f:Ljava/lang/String;

    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lq3/li;->g:Ljava/lang/String;

    return-object v0
.end method

.method public final f()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lq3/li;->h:Ljava/lang/String;

    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lq3/li;->i:Ljava/lang/String;

    return-object v0
.end method

.method public final j()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lq3/li;->e:Ljava/lang/String;

    return-object v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result v0

    iget-object v1, p0, Lq3/li;->e:Ljava/lang/String;

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-static {p1, v2, v1, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-object v1, p0, Lq3/li;->f:Ljava/lang/String;

    const/4 v2, 0x2

    invoke-static {p1, v2, v1, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-object v1, p0, Lq3/li;->g:Ljava/lang/String;

    const/4 v2, 0x3

    invoke-static {p1, v2, v1, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-object v1, p0, Lq3/li;->h:Ljava/lang/String;

    const/4 v2, 0x4

    invoke-static {p1, v2, v1, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-object v1, p0, Lq3/li;->i:Ljava/lang/String;

    const/4 v2, 0x5

    invoke-static {p1, v2, v1, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-object v1, p0, Lq3/li;->j:Lq3/ki;

    const/4 v2, 0x6

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/li;->k:Lq3/ki;

    const/4 v2, 0x7

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    invoke-static {p1, v0}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
