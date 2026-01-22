.class public interface abstract Lt8/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lt8/c$a;

    invoke-direct {v0}, Lt8/c$a;-><init>()V

    sput-object v0, Lt8/c;->a:Ljava/util/Map;

    return-void
.end method
