.class public final Li8/p2;
.super Lq7/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li8/p2$a;
    }
.end annotation


# static fields
.field public static final g:Li8/p2$a;


# instance fields
.field public f:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Li8/p2$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Li8/p2$a;-><init>(Lkotlin/jvm/internal/g;)V

    sput-object v0, Li8/p2;->g:Li8/p2$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    sget-object v0, Li8/p2;->g:Li8/p2$a;

    invoke-direct {p0, v0}, Lq7/a;-><init>(Lq7/g$c;)V

    return-void
.end method
