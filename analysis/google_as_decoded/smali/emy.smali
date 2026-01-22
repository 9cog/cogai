.class public final Lemy;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:J


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Loiy;->c:Loiy;

    .line 2
    .line 3
    const-string v1, "unit"

    .line 4
    .line 5
    invoke-static {v0, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Loiy;->d:Loiy;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Loiy;->compareTo(Ljava/lang/Enum;)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const-wide/16 v2, 0x258

    .line 15
    .line 16
    if-gtz v1, :cond_0

    .line 17
    .line 18
    sget-object v1, Loiy;->a:Loiy;

    .line 19
    .line 20
    invoke-static {v2, v3, v0, v1}, Logl;->x(JLoiy;Loiy;)J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    sget v2, Loiw;->b:I

    .line 25
    .line 26
    sget v2, Loix;->a:I

    .line 27
    .line 28
    add-long/2addr v0, v0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-static {v2, v3, v0}, Logy;->i(JLoiy;)J

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    :goto_0
    sput-wide v0, Lemy;->a:J

    .line 35
    .line 36
    return-void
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
