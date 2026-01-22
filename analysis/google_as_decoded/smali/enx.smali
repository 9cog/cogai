.class public final synthetic Lenx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lhel;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/common/storagestat/initializer/StorageStatsReleaseAppInitializer;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/common/storagestat/initializer/StorageStatsReleaseAppInitializer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lenx;->a:Lcom/google/android/apps/miphone/aiai/common/storagestat/initializer/StorageStatsReleaseAppInitializer;

    .line 5
    .line 6
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final m(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 5

    .line 1
    check-cast p1, Lent;

    .line 2
    .line 3
    iget-boolean v0, p1, Lent;->a:Z

    .line 4
    .line 5
    check-cast p2, Lent;

    .line 6
    .line 7
    iget-boolean v1, p2, Lent;->a:Z

    .line 8
    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    iget-wide v1, p1, Lent;->c:J

    .line 12
    .line 13
    iget-wide v3, p2, Lent;->c:J

    .line 14
    .line 15
    cmp-long p2, v1, v3

    .line 16
    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    :goto_0
    iget-object p0, p0, Lenx;->a:Lcom/google/android/apps/miphone/aiai/common/storagestat/initializer/StorageStatsReleaseAppInitializer;

    .line 22
    .line 23
    iget-wide p1, p1, Lent;->c:J

    .line 24
    .line 25
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/common/storagestat/initializer/StorageStatsReleaseAppInitializer;->a:Landroid/content/Context;

    .line 26
    .line 27
    invoke-static {p0, p1, p2, v0}, Lcom/google/android/apps/miphone/aiai/common/storagestat/initializer/StorageStatsReleaseAppInitializer;->b(Landroid/content/Context;JZ)V

    .line 28
    .line 29
    .line 30
    return-void
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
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
.end method
