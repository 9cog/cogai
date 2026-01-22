.class public final Ldyv;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ldyw;


# static fields
.field public static final a:Ldyv;

.field public static final b:Ldyv;


# instance fields
.field public final c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ldyv;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ldyv;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ldyv;->a:Ldyv;

    .line 8
    .line 9
    new-instance v0, Ldyv;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, v1}, Ldyv;-><init>(Z)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Ldyv;->b:Ldyv;

    .line 16
    .line 17
    return-void
    .line 18
.end method

.method private constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Ldyv;->c:Z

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
.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-boolean p0, p0, Ldyv;->c:Z

    .line 3
    .line 4
    if-eq v0, p0, :cond_0

    .line 5
    .line 6
    const-string p0, "FALSE"

    .line 7
    .line 8
    return-object p0

    .line 9
    :cond_0
    const-string p0, "TRUE"

    .line 10
    .line 11
    return-object p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
