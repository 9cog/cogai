.class public final Lt3/j;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lt3/j;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final e:Z

.field private final f:Z

.field private final g:Z

.field private final h:Z

.field private final i:Z

.field private final j:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lt3/p;

    invoke-direct {v0}, Lt3/p;-><init>()V

    sput-object v0, Lt3/j;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(ZZZZZZ)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput-boolean p1, p0, Lt3/j;->e:Z

    iput-boolean p2, p0, Lt3/j;->f:Z

    iput-boolean p3, p0, Lt3/j;->g:Z

    iput-boolean p4, p0, Lt3/j;->h:Z

    iput-boolean p5, p0, Lt3/j;->i:Z

    iput-boolean p6, p0, Lt3/j;->j:Z

    return-void
.end method


# virtual methods
.method public b()Z
    .locals 1

    iget-boolean v0, p0, Lt3/j;->j:Z

    return v0
.end method

.method public c()Z
    .locals 1

    iget-boolean v0, p0, Lt3/j;->g:Z

    return v0
.end method

.method public d()Z
    .locals 1

    iget-boolean v0, p0, Lt3/j;->h:Z

    return v0
.end method

.method public e()Z
    .locals 1

    iget-boolean v0, p0, Lt3/j;->e:Z

    return v0
.end method

.method public f()Z
    .locals 1

    iget-boolean v0, p0, Lt3/j;->i:Z

    return v0
.end method

.method public h()Z
    .locals 1

    iget-boolean v0, p0, Lt3/j;->f:Z

    return v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result p2

    invoke-virtual {p0}, Lt3/j;->e()Z

    move-result v0

    const/4 v1, 0x1

    invoke-static {p1, v1, v0}, Lc3/c;->c(Landroid/os/Parcel;IZ)V

    invoke-virtual {p0}, Lt3/j;->h()Z

    move-result v0

    const/4 v1, 0x2

    invoke-static {p1, v1, v0}, Lc3/c;->c(Landroid/os/Parcel;IZ)V

    invoke-virtual {p0}, Lt3/j;->c()Z

    move-result v0

    const/4 v1, 0x3

    invoke-static {p1, v1, v0}, Lc3/c;->c(Landroid/os/Parcel;IZ)V

    invoke-virtual {p0}, Lt3/j;->d()Z

    move-result v0

    const/4 v1, 0x4

    invoke-static {p1, v1, v0}, Lc3/c;->c(Landroid/os/Parcel;IZ)V

    invoke-virtual {p0}, Lt3/j;->f()Z

    move-result v0

    const/4 v1, 0x5

    invoke-static {p1, v1, v0}, Lc3/c;->c(Landroid/os/Parcel;IZ)V

    invoke-virtual {p0}, Lt3/j;->b()Z

    move-result v0

    const/4 v1, 0x6

    invoke-static {p1, v1, v0}, Lc3/c;->c(Landroid/os/Parcel;IZ)V

    invoke-static {p1, p2}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
