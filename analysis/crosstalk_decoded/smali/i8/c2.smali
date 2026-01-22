.class public final Li8/c2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li8/x0;
.implements Li8/r;


# static fields
.field public static final e:Li8/c2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Li8/c2;

    invoke-direct {v0}, Li8/c2;-><init>()V

    sput-object v0, Li8/c2;->e:Li8/c2;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 0

    return-void
.end method

.method public getParent()Li8/q1;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public i(Ljava/lang/Throwable;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    const-string v0, "NonDisposableHandle"

    return-object v0
.end method
