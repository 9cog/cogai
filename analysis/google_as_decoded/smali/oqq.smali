.class final Loqq;
.super Loqv;
.source "PG"


# static fields
.field public static final a:Loqq;

.field private static final b:Loqp;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Loqq;

    .line 2
    .line 3
    invoke-direct {v0}, Loqq;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Loqq;->a:Loqq;

    .line 7
    .line 8
    new-instance v0, Loqp;

    .line 9
    .line 10
    invoke-direct {v0}, Loqp;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Loqq;->b:Loqp;

    .line 14
    .line 15
    return-void
    .line 16
    .line 17
    .line 18
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Loqv;-><init>()V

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
.method public final a(Ljava/lang/Class;)Loft;
    .locals 0

    .line 1
    sget-object p0, Loqq;->b:Loqp;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Loqp;->get(Ljava/lang/Class;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Loft;

    .line 8
    .line 9
    return-object p0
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
