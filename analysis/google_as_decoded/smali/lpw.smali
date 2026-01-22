.class public final Llpw;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llpz;

.field public static final b:Llpy;


# instance fields
.field public final c:Ljava/util/Map;

.field public final d:Ljava/util/Map;

.field public final e:Llpz;

.field public f:Llpy;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Llpu;

    .line 2
    .line 3
    invoke-direct {v0}, Llpu;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Llpw;->a:Llpz;

    .line 7
    .line 8
    new-instance v0, Llpv;

    .line 9
    .line 10
    invoke-direct {v0}, Llpv;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Llpw;->b:Llpy;

    .line 14
    .line 15
    return-void
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Llpz;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Llpw;->c:Ljava/util/Map;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Llpw;->d:Ljava/util/Map;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Llpw;->f:Llpy;

    .line 20
    .line 21
    iput-object p1, p0, Llpw;->e:Llpz;

    .line 22
    .line 23
    return-void
    .line 24
    .line 25
.end method
