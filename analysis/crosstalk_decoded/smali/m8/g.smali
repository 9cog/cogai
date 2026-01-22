.class final Lm8/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq7/d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lq7/d<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field public static final e:Lm8/g;

.field private static final f:Lq7/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lm8/g;

    invoke-direct {v0}, Lm8/g;-><init>()V

    sput-object v0, Lm8/g;->e:Lm8/g;

    sget-object v0, Lq7/h;->e:Lq7/h;

    sput-object v0, Lm8/g;->f:Lq7/g;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getContext()Lq7/g;
    .locals 1

    sget-object v0, Lm8/g;->f:Lq7/g;

    return-object v0
.end method

.method public resumeWith(Ljava/lang/Object;)V
    .locals 0

    return-void
.end method
