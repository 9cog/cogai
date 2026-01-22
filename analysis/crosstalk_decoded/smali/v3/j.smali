.class public final Lv3/j;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lv3/j;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field final e:I

.field final f:Lb3/l0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lv3/k;

    invoke-direct {v0}, Lv3/k;-><init>()V

    sput-object v0, Lv3/j;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method constructor <init>(ILb3/l0;)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput p1, p0, Lv3/j;->e:I

    iput-object p2, p0, Lv3/j;->f:Lb3/l0;

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result v0

    iget v1, p0, Lv3/j;->e:I

    const/4 v2, 0x1

    invoke-static {p1, v2, v1}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget-object v1, p0, Lv3/j;->f:Lb3/l0;

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    invoke-static {p1, v0}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
