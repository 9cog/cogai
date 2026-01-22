.class public final Lb3/n0;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lb3/n0;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field final e:I

.field final f:Landroid/os/IBinder;

.field private final g:Ly2/a;

.field private final h:Z

.field private final i:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lb3/o0;

    invoke-direct {v0}, Lb3/o0;-><init>()V

    sput-object v0, Lb3/n0;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method constructor <init>(ILandroid/os/IBinder;Ly2/a;ZZ)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput p1, p0, Lb3/n0;->e:I

    iput-object p2, p0, Lb3/n0;->f:Landroid/os/IBinder;

    iput-object p3, p0, Lb3/n0;->g:Ly2/a;

    iput-boolean p4, p0, Lb3/n0;->h:Z

    iput-boolean p5, p0, Lb3/n0;->i:Z

    return-void
.end method


# virtual methods
.method public final b()Ly2/a;
    .locals 1

    iget-object v0, p0, Lb3/n0;->g:Ly2/a;

    return-object v0
.end method

.method public final c()Lb3/k;
    .locals 1

    iget-object v0, p0, Lb3/n0;->f:Landroid/os/IBinder;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    invoke-static {v0}, Lb3/k$a;->j(Landroid/os/IBinder;)Lb3/k;

    move-result-object v0

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    :cond_0
    const/4 v1, 0x1

    if-ne p0, p1, :cond_1

    return v1

    :cond_1
    instance-of v2, p1, Lb3/n0;

    if-nez v2, :cond_2

    return v0

    :cond_2
    check-cast p1, Lb3/n0;

    iget-object v2, p0, Lb3/n0;->g:Ly2/a;

    iget-object v3, p1, Lb3/n0;->g:Ly2/a;

    invoke-virtual {v2, v3}, Ly2/a;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {p0}, Lb3/n0;->c()Lb3/k;

    move-result-object v2

    invoke-virtual {p1}, Lb3/n0;->c()Lb3/k;

    move-result-object p1

    invoke-static {v2, p1}, Lb3/q;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    return v1

    :cond_3
    return v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result v0

    iget v1, p0, Lb3/n0;->e:I

    const/4 v2, 0x1

    invoke-static {p1, v2, v1}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget-object v1, p0, Lb3/n0;->f:Landroid/os/IBinder;

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static {p1, v2, v1, v3}, Lc3/c;->h(Landroid/os/Parcel;ILandroid/os/IBinder;Z)V

    iget-object v1, p0, Lb3/n0;->g:Ly2/a;

    const/4 v2, 0x3

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-boolean p2, p0, Lb3/n0;->h:Z

    const/4 v1, 0x4

    invoke-static {p1, v1, p2}, Lc3/c;->c(Landroid/os/Parcel;IZ)V

    iget-boolean p2, p0, Lb3/n0;->i:Z

    const/4 v1, 0x5

    invoke-static {p1, v1, p2}, Lc3/c;->c(Landroid/os/Parcel;IZ)V

    invoke-static {p1, v0}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
