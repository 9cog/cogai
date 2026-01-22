.class public final Lt3/d;
.super Lc3/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lt3/d$a;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lt3/d;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final e:J

.field private final f:I

.field private final g:Z

.field private final h:Lo3/f0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lt3/m;

    invoke-direct {v0}, Lt3/m;-><init>()V

    sput-object v0, Lt3/d;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method constructor <init>(JIZLo3/f0;)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput-wide p1, p0, Lt3/d;->e:J

    iput p3, p0, Lt3/d;->f:I

    iput-boolean p4, p0, Lt3/d;->g:Z

    iput-object p5, p0, Lt3/d;->h:Lo3/f0;

    return-void
.end method


# virtual methods
.method public b()I
    .locals 1

    iget v0, p0, Lt3/d;->f:I

    return v0
.end method

.method public c()J
    .locals 2

    iget-wide v0, p0, Lt3/d;->e:J

    return-wide v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 6

    instance-of v0, p1, Lt3/d;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    check-cast p1, Lt3/d;

    iget-wide v2, p0, Lt3/d;->e:J

    iget-wide v4, p1, Lt3/d;->e:J

    cmp-long v0, v2, v4

    if-nez v0, :cond_1

    iget v0, p0, Lt3/d;->f:I

    iget v2, p1, Lt3/d;->f:I

    if-ne v0, v2, :cond_1

    iget-boolean v0, p0, Lt3/d;->g:Z

    iget-boolean v2, p1, Lt3/d;->g:Z

    if-ne v0, v2, :cond_1

    iget-object v0, p0, Lt3/d;->h:Lo3/f0;

    iget-object p1, p1, Lt3/d;->h:Lo3/f0;

    invoke-static {v0, p1}, Lb3/q;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    return v1
.end method

.method public hashCode()I
    .locals 3

    const/4 v0, 0x3

    new-array v0, v0, [Ljava/lang/Object;

    iget-wide v1, p0, Lt3/d;->e:J

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    iget v1, p0, Lt3/d;->f:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x1

    aput-object v1, v0, v2

    iget-boolean v1, p0, Lt3/d;->g:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const/4 v2, 0x2

    aput-object v1, v0, v2

    invoke-static {v0}, Lb3/q;->b([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "LastLocationRequest["

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lt3/d;->e:J

    const-wide v3, 0x7fffffffffffffffL

    cmp-long v5, v1, v3

    if-eqz v5, :cond_0

    const-string v1, "maxAge="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lt3/d;->e:J

    invoke-static {v1, v2, v0}, Lo3/m0;->c(JLjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    :cond_0
    iget v1, p0, Lt3/d;->f:I

    if-eqz v1, :cond_1

    const-string v1, ", "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lt3/d;->f:I

    invoke-static {v1}, Lt3/w;->b(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    iget-boolean v1, p0, Lt3/d;->g:Z

    if-eqz v1, :cond_2

    const-string v1, ", bypass"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_2
    iget-object v1, p0, Lt3/d;->h:Lo3/f0;

    if-eqz v1, :cond_3

    const-string v1, ", impersonation="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lt3/d;->h:Lo3/f0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :cond_3
    const/16 v1, 0x5d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result v0

    invoke-virtual {p0}, Lt3/d;->c()J

    move-result-wide v1

    const/4 v3, 0x1

    invoke-static {p1, v3, v1, v2}, Lc3/c;->k(Landroid/os/Parcel;IJ)V

    invoke-virtual {p0}, Lt3/d;->b()I

    move-result v1

    const/4 v2, 0x2

    invoke-static {p1, v2, v1}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget-boolean v1, p0, Lt3/d;->g:Z

    const/4 v2, 0x3

    invoke-static {p1, v2, v1}, Lc3/c;->c(Landroid/os/Parcel;IZ)V

    iget-object v1, p0, Lt3/d;->h:Lo3/f0;

    const/4 v2, 0x5

    const/4 v3, 0x0

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    invoke-static {p1, v0}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
