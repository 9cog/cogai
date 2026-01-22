.class public final Legm;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lecn;


# static fields
.field static final a:Lhee;

.field static final b:Lhee;

.field public static final c:Legm;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const v0, 0x186a0

    .line 2
    .line 3
    .line 4
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Lhee;

    .line 9
    .line 10
    const-string v2, "Location__min_travel_distance_meters"

    .line 11
    .line 12
    invoke-direct {v1, v2, v0}, Lhee;-><init>(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 13
    .line 14
    .line 15
    sput-object v1, Legm;->a:Lhee;

    .line 16
    .line 17
    const/16 v0, 0x5460

    .line 18
    .line 19
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Lhee;

    .line 24
    .line 25
    const-string v2, "Location__min_update_interval_seconds"

    .line 26
    .line 27
    invoke-direct {v1, v2, v0}, Lhee;-><init>(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 28
    .line 29
    .line 30
    sput-object v1, Legm;->b:Lhee;

    .line 31
    .line 32
    new-instance v0, Legm;

    .line 33
    .line 34
    invoke-direct {v0}, Legm;-><init>()V

    .line 35
    .line 36
    .line 37
    sput-object v0, Legm;->c:Legm;

    .line 38
    .line 39
    return-void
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;Lhei;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lego;

    .line 2
    .line 3
    iget p0, p1, Lego;->b:I

    .line 4
    .line 5
    iget-wide v0, p1, Lego;->a:J

    .line 6
    .line 7
    if-gtz p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Legm;->a:Lhee;

    .line 10
    .line 11
    invoke-static {p2, p0}, Lhfc;->e(Lhei;Lhee;)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    :cond_0
    const-wide/16 v2, 0x0

    .line 20
    .line 21
    cmp-long p1, v0, v2

    .line 22
    .line 23
    if-lez p1, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    sget-object p1, Legm;->b:Lhee;

    .line 27
    .line 28
    invoke-static {p2, p1}, Lhfc;->e(Lhei;Lhee;)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    int-to-long v0, p1

    .line 37
    :goto_0
    new-instance p1, Legc;

    .line 38
    .line 39
    invoke-direct {p1, v0, v1, p0}, Legc;-><init>(JI)V

    .line 40
    .line 41
    .line 42
    return-object p1
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method
