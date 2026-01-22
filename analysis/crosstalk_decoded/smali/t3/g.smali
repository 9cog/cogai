.class public final Lt3/g;
.super Lc3/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lt3/g$a;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lt3/g;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final e:Ljava/util/List;

.field private final f:Z

.field private final g:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lt3/n;

    invoke-direct {v0}, Lt3/n;-><init>()V

    sput-object v0, Lt3/g;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method constructor <init>(Ljava/util/List;ZZ)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput-object p1, p0, Lt3/g;->e:Ljava/util/List;

    iput-boolean p2, p0, Lt3/g;->f:Z

    iput-boolean p3, p0, Lt3/g;->g:Z

    return-void
.end method


# virtual methods
.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 3

    iget-object p2, p0, Lt3/g;->e:Ljava/util/List;

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result v0

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-static {p1, v1, p2, v2}, Lc3/c;->r(Landroid/os/Parcel;ILjava/util/List;Z)V

    iget-boolean p2, p0, Lt3/g;->f:Z

    const/4 v1, 0x2

    invoke-static {p1, v1, p2}, Lc3/c;->c(Landroid/os/Parcel;IZ)V

    iget-boolean p2, p0, Lt3/g;->g:Z

    const/4 v1, 0x3

    invoke-static {p1, v1, p2}, Lc3/c;->c(Landroid/os/Parcel;IZ)V

    invoke-static {p1, v0}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
