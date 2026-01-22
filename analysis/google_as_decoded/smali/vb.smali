.class final Lvb;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lpz;

.field public static final b:Ljava/util/Comparator;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lpz;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lpz;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lvb;->a:Lpz;

    .line 8
    .line 9
    new-instance v0, Luz;

    .line 10
    .line 11
    invoke-direct {v0}, Luz;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lvb;->b:Ljava/util/Comparator;

    .line 15
    .line 16
    return-void
    .line 17
    .line 18
.end method
