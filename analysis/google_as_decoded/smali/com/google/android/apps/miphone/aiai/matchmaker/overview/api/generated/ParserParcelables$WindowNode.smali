.class public final Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;


# instance fields
.field public displayId:I

.field public height:I

.field public left:I

.field public rootViewNode:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$ViewNode;

.field public top:I

.field public width:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfrj;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lfrj;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 8
    .line 9
    return-void
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-direct {p0, p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;->readFromParcel(Landroid/os/Parcel;)V

    return-void
.end method

.method public static create()Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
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
.end method

.method private readFromParcel(Landroid/os/Parcel;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;->displayId:I

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;->rootViewNode:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$ViewNode;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$ViewNode;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$ViewNode;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;->rootViewNode:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$ViewNode;

    .line 26
    .line 27
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;->left:I

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;->top:I

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;->width:I

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    iput p1, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;->height:I

    .line 50
    .line 51
    return-void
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
.end method


# virtual methods
.method public describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
    .line 3
    .line 4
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
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;->displayId:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;->rootViewNode:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$ViewNode;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;->rootViewNode:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$ViewNode;

    .line 20
    .line 21
    invoke-virtual {v0, p1, p2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$ViewNode;->writeToParcel(Landroid/os/Parcel;I)V

    .line 22
    .line 23
    .line 24
    :goto_0
    iget p2, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;->left:I

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 27
    .line 28
    .line 29
    iget p2, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;->top:I

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 32
    .line 33
    .line 34
    iget p2, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;->width:I

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 37
    .line 38
    .line 39
    iget p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ParserParcelables$WindowNode;->height:I

    .line 40
    .line 41
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeInt(I)V

    .line 42
    .line 43
    .line 44
    return-void
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method
