.class public abstract Li8/g1;
.super Li8/g0;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li8/g1$a;
    }
.end annotation


# static fields
.field public static final g:Li8/g1$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Li8/g1$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Li8/g1$a;-><init>(Lkotlin/jvm/internal/g;)V

    sput-object v0, Li8/g1;->g:Li8/g1$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Li8/g0;-><init>()V

    return-void
.end method
