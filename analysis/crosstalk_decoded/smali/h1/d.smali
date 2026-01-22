.class public final Lh1/d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh1/d$a;
    }
.end annotation


# static fields
.field public static final a:Lh1/d$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lh1/d$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lh1/d$a;-><init>(Lkotlin/jvm/internal/g;)V

    sput-object v0, Lh1/d;->a:Lh1/d$a;

    return-void
.end method
