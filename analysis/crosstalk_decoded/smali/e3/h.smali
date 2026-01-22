.class public Le3/h;
.super Lc3/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le3/h$a;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Le3/h;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final e:I

.field private final f:I

.field private final g:Ljava/lang/Long;

.field private final h:Ljava/lang/Long;

.field private final i:I

.field private final j:Le3/h$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Le3/m;

    invoke-direct {v0}, Le3/m;-><init>()V

    sput-object v0, Le3/h;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(IILjava/lang/Long;Ljava/lang/Long;I)V
    .locals 2

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput p1, p0, Le3/h;->e:I

    iput p2, p0, Le3/h;->f:I

    iput-object p3, p0, Le3/h;->g:Ljava/lang/Long;

    iput-object p4, p0, Le3/h;->h:Ljava/lang/Long;

    iput p5, p0, Le3/h;->i:I

    if-eqz p3, :cond_0

    if-eqz p4, :cond_0

    invoke-virtual {p4}, Ljava/lang/Long;->longValue()J

    move-result-wide p1

    const-wide/16 v0, 0x0

    cmp-long p5, p1, v0

    if-eqz p5, :cond_0

    new-instance p1, Le3/h$a;

    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide p2

    invoke-virtual {p4}, Ljava/lang/Long;->longValue()J

    move-result-wide p4

    invoke-direct {p1, p2, p3, p4, p5}, Le3/h$a;-><init>(JJ)V

    :goto_0
    iput-object p1, p0, Le3/h;->j:Le3/h$a;

    return-void

    :cond_0
    const/4 p1, 0x0

    goto :goto_0
.end method


# virtual methods
.method public b()I
    .locals 1

    iget v0, p0, Le3/h;->i:I

    return v0
.end method

.method public c()I
    .locals 1

    iget v0, p0, Le3/h;->f:I

    return v0
.end method

.method public d()I
    .locals 1

    iget v0, p0, Le3/h;->e:I

    return v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 3

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result p2

    invoke-virtual {p0}, Le3/h;->d()I

    move-result v0

    const/4 v1, 0x1

    invoke-static {p1, v1, v0}, Lc3/c;->i(Landroid/os/Parcel;II)V

    invoke-virtual {p0}, Le3/h;->c()I

    move-result v0

    const/4 v1, 0x2

    invoke-static {p1, v1, v0}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget-object v0, p0, Le3/h;->g:Ljava/lang/Long;

    const/4 v1, 0x3

    const/4 v2, 0x0

    invoke-static {p1, v1, v0, v2}, Lc3/c;->l(Landroid/os/Parcel;ILjava/lang/Long;Z)V

    iget-object v0, p0, Le3/h;->h:Ljava/lang/Long;

    const/4 v1, 0x4

    invoke-static {p1, v1, v0, v2}, Lc3/c;->l(Landroid/os/Parcel;ILjava/lang/Long;Z)V

    invoke-virtual {p0}, Le3/h;->b()I

    move-result v0

    const/4 v1, 0x5

    invoke-static {p1, v1, v0}, Lc3/c;->i(Landroid/os/Parcel;II)V

    invoke-static {p1, p2}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
